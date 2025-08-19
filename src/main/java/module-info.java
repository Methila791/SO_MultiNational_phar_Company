module com.example.so_multinational_phar_company {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.so_multinational_phar_company to javafx.fxml;
    exports com.example.so_multinational_phar_company;
}