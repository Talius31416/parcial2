module org.uniquindio.edu.co.p2.parcial2prog2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.uniquindio.edu.co.p2.parcial2prog2 to javafx.fxml;
    exports org.uniquindio.edu.co.p2.parcial2prog2;
}