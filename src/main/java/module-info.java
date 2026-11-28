module com.example.sistema_inventario3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistema_inventario3 to javafx.fxml;
    exports com.example.sistema_inventario3;
}