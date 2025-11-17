module com.example.sistemamanejoasignaturasproyectoads {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemamanejoasignaturasproyectoads to javafx.fxml;
    exports com.example.sistemamanejoasignaturasproyectoads;
}