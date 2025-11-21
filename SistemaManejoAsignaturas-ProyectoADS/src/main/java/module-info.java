module com.example.sistemamanejoasignaturasproyectoads {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemamanejoasignaturasproyectoads to javafx.fxml;
    exports com.example.sistemamanejoasignaturasproyectoads;
    exports com.example.sistemamanejoasignaturasproyectoads.Controladores;
    opens com.example.sistemamanejoasignaturasproyectoads.Controladores to javafx.fxml;
    exports com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces;
    opens com.example.sistemamanejoasignaturasproyectoads.ControladoresInterfaces to javafx.fxml;
}