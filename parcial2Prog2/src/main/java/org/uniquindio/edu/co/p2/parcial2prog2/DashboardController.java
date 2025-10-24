package org.uniquindio.edu.co.p2.parcial2prog2;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.uniquindio.edu.co.p2.parcial2prog2.model.*;

import java.util.List;
import java.util.Optional;

public class DashboardController {

    @FXML private TableView<InmuebleComponent> tableInmuebles;
    @FXML private TableColumn<InmuebleComponent, String> colId;
    @FXML private TableColumn<InmuebleComponent, String> colDescripcion;
    @FXML private TableColumn<InmuebleComponent, String> colCiudad;
    @FXML private TableColumn<InmuebleComponent, Integer> colHabitaciones;
    @FXML private TableColumn<InmuebleComponent, Integer> colPisos;
    @FXML private TableColumn<InmuebleComponent, String> colPrecio;

    // Formulario embebido en el dashboard
    @FXML private VBox formPane;
    @FXML private TextField txtId;
    @FXML private TextField txtCiudad;
    @FXML private Spinner<Integer> spHabit;
    @FXML private Spinner<Integer> spPisos;
    @FXML private TextField txtPrecio;
    @FXML private ComboBox<TipoInmueble> cbTipo;

    // Menú de extras (según código: Piscina, Garaje)
    @FXML private MenuButton menuExtras;
    @FXML private CheckMenuItem miPiscina;
    @FXML private Spinner<Integer> spGarajes;

    private enum Mode { CREAR, ACTUALIZAR }
    private Mode mode = Mode.CREAR;
    private String idSeleccionadoParaActualizar = null;

    private final EmpresaFacade facade = new EmpresaFacade();
    private final ObservableList<InmuebleComponent> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar columnas
        colId.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getId()));
        colDescripcion.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getDescripcion()));
        colCiudad.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCiudad()));
        colHabitaciones.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getHabitaciones()));
        colPisos.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getNumeroDePisos()));
        colPrecio.setCellValueFactory(c -> new ReadOnlyStringWrapper("$" + String.format("%,d", c.getValue().getPrecio())));

        tableInmuebles.setItems(data);
        recargarDatos();

        // Inicializar combos y spinners del formulario
        cbTipo.getItems().setAll(TipoInmueble.values());
        spHabit.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 50, 0));
        spPisos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
        spGarajes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));

        // Actualizar texto del menú Extras según selección
        miPiscina.selectedProperty().addListener((obs, a, b) -> actualizarTextoMenuExtras());
        spGarajes.valueProperty().addListener((obs, a, b) -> actualizarTextoMenuExtras());
        actualizarTextoMenuExtras();
    }

    private void actualizarTextoMenuExtras() {
        String extras = "";
        if (miPiscina.isSelected()) extras += (extras.isEmpty() ? "" : ", ") + "Piscina";
        int g = spGarajes.getValue() == null ? 0 : spGarajes.getValue();
        if (g > 0) extras += (extras.isEmpty() ? "" : ", ") + (g + " Garaje(s)");
        menuExtras.setText(extras.isEmpty() ? "Seleccionar extras" : extras);
    }

    private void recargarDatos() {
        List<InmuebleComponent> lista = facade.obtenerInmuebles();
        data.setAll(lista);
    }

    // Acciones barra lateral
    @FXML
    private void onCrear() {
        mostrarFormularioCrear();
    }

    @FXML
    private void onActualizar() {
        InmuebleComponent seleccionado = tableInmuebles.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarInfo("Seleccione un inmueble a actualizar");
            return;
        }
        mostrarFormularioActualizar(seleccionado);
    }

    @FXML
    private void onEliminar() {
        InmuebleComponent seleccionado = tableInmuebles.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarInfo("Seleccione un inmueble a eliminar");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Está seguro de eliminar el inmueble con ID " + seleccionado.getId() + "?");
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            facade.eliminarInmueble(seleccionado.getId());
            recargarDatos();
        }
    }

    // Botones del formulario
    @FXML
    private void onGuardar() {
        try {
            validarFormulario();
            Inmueble base = new Inmueble.Builder()
                    .id(txtId.getText().trim())
                    .ciudad(txtCiudad.getText().trim())
                    .habitaciones(spHabit.getValue())
                    .numeroDePisos(spPisos.getValue())
                    .precio(Long.parseLong(txtPrecio.getText().replace(",", "").trim()))
                    .tipoInmueble(cbTipo.getValue())
                    .build();

            boolean piscina = miPiscina.isSelected();
            int garajes = spGarajes.getValue() == null ? 0 : spGarajes.getValue();

            if (mode == Mode.CREAR) {
                facade.crearInmueble(base, piscina, garajes);
            } else {
                facade.actualizarInmueble(idSeleccionadoParaActualizar, base, piscina, garajes);
            }
            recargarDatos();
            ocultarFormulario();
        } catch (Exception ex) {
            mostrarError(ex.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        ocultarFormulario();
    }

    private void validarFormulario() {
        if (txtId.getText().isBlank() || txtCiudad.getText().isBlank() || cbTipo.getValue() == null) {
            throw new IllegalArgumentException("Complete los campos obligatorios");
        }
        Long.parseLong(txtPrecio.getText().replace(",", "").trim());
    }

    private void mostrarFormularioCrear() {
        mode = Mode.CREAR;
        idSeleccionadoParaActualizar = null;
        limpiarFormulario();
        formPane.setVisible(true);
        formPane.setManaged(true);
    }

    private void mostrarFormularioActualizar(InmuebleComponent sel) {
        mode = Mode.ACTUALIZAR;
        idSeleccionadoParaActualizar = sel.getId();
        limpiarFormulario();
        txtId.setText(sel.getId());
        txtCiudad.setText(sel.getCiudad());
        spHabit.getValueFactory().setValue(sel.getHabitaciones());
        spPisos.getValueFactory().setValue(sel.getNumeroDePisos());
        txtPrecio.setText(String.valueOf(sel.getPrecio()));
        // Deducir tipo del texto de descripción (prefijo con enum)
        for (TipoInmueble t : TipoInmueble.values()) {
            if (sel.getDescripcion().toUpperCase().startsWith(t.toString())) {
                cbTipo.getSelectionModel().select(t);
                break;
            }
        }
        // Extras no se pueden inferir con precisión del decorador sin introspección; dejar valores por defecto
        miPiscina.setSelected(false);
        spGarajes.getValueFactory().setValue(0);
        actualizarTextoMenuExtras();
        formPane.setVisible(true);
        formPane.setManaged(true);
    }

    private void ocultarFormulario() {
        formPane.setVisible(false);
        formPane.setManaged(false);
    }

    private void limpiarFormulario() {
        txtId.clear();
        txtCiudad.clear();
        spHabit.getValueFactory().setValue(0);
        spPisos.getValueFactory().setValue(1);
        txtPrecio.clear();
        cbTipo.getSelectionModel().clearSelection();
        miPiscina.setSelected(false);
        spGarajes.getValueFactory().setValue(0);
        actualizarTextoMenuExtras();
    }

    private void mostrarInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    private void mostrarError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
