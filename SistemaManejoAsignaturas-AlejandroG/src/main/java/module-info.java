module com.example.sistemamanejoasignaturas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.sistemamanejoasignaturas to javafx.fxml;
    opens com.example.sistemamanejoasignaturas.Controladores to javafx.fxml;
    opens com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos to javafx.fxml;
    opens com.example.sistemamanejoasignaturas.Controladores.ControladoresAcademicos.ControladoresCrearAsignatura to javafx.fxml;
    exports com.example.sistemamanejoasignaturas;
}