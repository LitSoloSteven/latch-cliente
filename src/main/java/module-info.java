module ni.edu.uam.proyectofinalprogramacionappescritorio {
    requires ni.edu.uam.proyectofinalprogramacionappescritorio.contrato;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires java.prefs;
    requires java.desktop;
    requires com.google.gson;
    requires static lombok;

    opens ni.edu.uam.proyectofinalprogramacionappescritorio to javafx.fxml;
    exports ni.edu.uam.proyectofinalprogramacionappescritorio;
    opens ni.edu.uam.proyectofinalprogramacionappescritorio.controller to javafx.fxml;
    opens ni.edu.uam.proyectofinalprogramacionappescritorio.cliente to com.google.gson;
}
