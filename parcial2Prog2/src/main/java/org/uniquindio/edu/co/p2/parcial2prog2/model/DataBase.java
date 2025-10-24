package org.uniquindio.edu.co.p2.parcial2prog2.model;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

//Clase con Singleton que usa una base de datos única

public class DataBase {
    private static DataBase instance;
    private ArrayList<InmuebleComponent> listaInmuebles;

    private DataBase() {
        this.listaInmuebles = new ArrayList<>();
        cargarDatosIniciales();
    }

    // (CREATE)
    public void createInmueble() {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese el id del inmueble: ");
        String id = sc.nextLine();

        Optional<InmuebleComponent> located = findInmueble(id);
        if (located.isPresent()) {
            throw new IllegalArgumentException("El inmueble ya existe en la base de datos");
        }

        TipoInmueble tipoInmueble = requestTipoInmueble();

        System.out.println("ingrese la ciudad del inmueble: ");
        String ciudad = sc.nextLine();

        System.out.println("ingrese el numero de habitaciones: ");
        int habitaciones = sc.nextInt();

        System.out.println("ingrese el precio del inmueble: ");
        long precio = sc.nextLong();

        System.out.println("ingrese numero de pisos: ");
        int pisos = sc.nextInt();


        Inmueble newInmueble = new Inmueble.Builder()
            .tipoInmueble(tipoInmueble)
            .ciudad(ciudad)
            .habitaciones(habitaciones)
            .id(id)
            .precio(precio)
            .numeroDePisos(pisos)
            .build();

        InmuebleComponent inmuebleComponent = new InmuebleBase(newInmueble);

        inmuebleComponent = agregarCaracteristicas(inmuebleComponent);
        
        listaInmuebles.add(inmuebleComponent);
        System.out.println("inmueble creado correctamente");
        System.out.println("Precio final: $" + inmuebleComponent.getPrecio());
    }

    // Acá se usa el patron Facade para agregar caracteristicas adicionales a los inmuebles
    
    private InmuebleComponent agregarCaracteristicas(InmuebleComponent inmueble) {
        Scanner sc = new Scanner(System.in);
        boolean agregarMas = true;
        
        while (agregarMas) {
            System.out.println("\n¿Desea agregar características adicionales?");
            System.out.println("1. Piscina (+$50.000.000)");
            System.out.println("2. Garaje (+$15.000.000 por espacio)");
            System.out.println("0. No agregar más características");
            
            int opcion = sc.nextInt();
            
            switch (opcion) {
                case 1:
                    inmueble = new ConPiscina(inmueble);
                    System.out.println("✓ Piscina agregada");
                    break;
                case 2:
                    System.out.println("¿Cuántos espacios de garaje?");
                    int espacios = sc.nextInt();
                    inmueble = new ConGaraje(inmueble, espacios);
                    System.out.println("✓ Garaje agregado");
                    break;
                case 0:
                    agregarMas = false;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
            
            if (opcion != 0 && opcion >= 1 && opcion <= 5) {
                System.out.println("Precio actual: $" + inmueble.getPrecio());
            }
        }
        
        return inmueble;
    }

    // (READ)
    public void readInmueble() {
        System.out.println("-----------Lista de inmuebles------------");
        String inmuebles = "\n";
        for (InmuebleComponent inmueble : listaInmuebles) {
            inmuebles += "ID: " + inmueble.getId() + "\n";
            inmuebles += "Descripción: " + inmueble.getDescripcion() + "\n";
            inmuebles += "Ciudad: " + inmueble.getCiudad() + "\n";
            inmuebles += "Habitaciones: " + inmueble.getHabitaciones() + "\n";
            inmuebles += "Pisos: " + inmueble.getNumeroDePisos() + "\n";
            inmuebles += "Precio: $" + inmueble.getPrecio() + "\n";
            inmuebles += "------------------------\n";
        }
        System.out.println(inmuebles);
    }

    // (UPDATE)
    public void updateInmueble(String id) {
        Optional<InmuebleComponent> located = findInmueble(id);
        if (located.isPresent()) {
            deleteInmueble(located.get().getId());
            this.createInmueble();
            System.out.println("Inmueble actualizado correctamente");
        } else {
            throw new IllegalArgumentException("El inmueble no existe en la base de datos");
        }
    }

    // (DELETE)
    public void deleteInmueble(String id) {
        Optional<InmuebleComponent> located = findInmueble(id);
        if (!located.isPresent()) {
            System.out.println("Inmueble a eliminar no existe en la base de datos");
        }
        listaInmuebles.remove(located.orElse(null));
    }

    public Optional<InmuebleComponent> findInmueble(String id) {
        return listaInmuebles.stream()
            .filter(inmueble -> inmueble.getId().equals(id))
            .findFirst();
    }

    private TipoInmueble requestTipoInmueble() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione el tipo de inmueble:");

        while (true) {
            System.out.println("1. CASA\n2. APARTAMENTO\n3. FINCA\n4. LOCAL");
            int tipoInmueble = sc.nextInt();

            switch (tipoInmueble) {
                case 1:
                    return TipoInmueble.CASA;
                case 2:
                    return TipoInmueble.APARTAMENTO;
                case 3:
                    return TipoInmueble.FINCA;
                case 4:
                    return TipoInmueble.LOCAL;
                default:
                    System.out.println("tipo de inmueble no válida, intente nuevamente.");
            }
        }
    }

    public static DataBase getInstance () {
        if (instance == null) {
            instance = new DataBase();
        }
        return instance;
    }

    // NUEVOS MÉTODOS PARA INTEGRACIÓN CON LA UI
    public ArrayList<InmuebleComponent> getListaInmuebles() {
        return listaInmuebles;
    }

    public InmuebleComponent construirComponente(Inmueble base, boolean piscina, Integer garajes) {
        InmuebleComponent comp = new InmuebleBase(base);
        if (piscina) {
            comp = new ConPiscina(comp);
        }
        if (garajes != null && garajes > 0) {
            comp = new ConGaraje(comp, garajes);
        }
        return comp;
    }

    public void createInmueble(Inmueble base, boolean piscina, Integer garajes) {
        Optional<InmuebleComponent> located = findInmueble(base.getId());
        if (located.isPresent()) {
            throw new IllegalArgumentException("El inmueble ya existe en la base de datos");
        }
        InmuebleComponent comp = construirComponente(base, piscina, garajes);
        listaInmuebles.add(comp);
    }

    public void updateInmueble(String id, Inmueble base, boolean piscina, Integer garajes) {
        Optional<InmuebleComponent> located = findInmueble(id);
        if (located.isPresent()) {
            // Si cambia el id, asegurarse de no duplicar existentes
            if (!base.getId().equals(id) && findInmueble(base.getId()).isPresent()) {
                throw new IllegalArgumentException("Ya existe otro inmueble con el ID especificado");
            }
            listaInmuebles.remove(located.get());
            InmuebleComponent comp = construirComponente(base, piscina, garajes);
            listaInmuebles.add(comp);
        } else {
            throw new IllegalArgumentException("El inmueble no existe en la base de datos");
        }
    }

    private void cargarDatosIniciales() {
        if (listaInmuebles == null) {
            listaInmuebles = new ArrayList<>();
        }
        if (!listaInmuebles.isEmpty()) {
            return;
        }

        Inmueble casa = new Inmueble.Builder()
                .tipoInmueble(TipoInmueble.CASA)
                .ciudad("Armenia")
                .habitaciones(3)
                .numeroDePisos(2)
                .precio(180000000L)
                .id("CASA-001")
                .build();
        InmuebleComponent inmueble1 = new InmuebleBase(casa);


        Inmueble apartamento = new Inmueble.Builder()
                .tipoInmueble(TipoInmueble.APARTAMENTO)
                .ciudad("Pereira")
                .habitaciones(2)
                .numeroDePisos(1)
                .precio(220000000L)
                .id("APTO-101")
                .build();
        InmuebleComponent inmueble2 = new ConPiscina(new InmuebleBase(apartamento));

        Inmueble finca = new Inmueble.Builder()
                .tipoInmueble(TipoInmueble.FINCA)
                .ciudad("Calarcá")
                .habitaciones(5)
                .numeroDePisos(1)
                .precio(350000000L)
                .id("FINCA-777")
                .build();
        InmuebleComponent inmueble3 = new ConPiscina(new ConGaraje(new InmuebleBase(finca), 2));

        listaInmuebles.add(inmueble1);
        listaInmuebles.add(inmueble2);
        listaInmuebles.add(inmueble3);
    }
}
