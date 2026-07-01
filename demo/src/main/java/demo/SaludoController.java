package demo;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SaludoController {

    public static String mensaje;

    @FXML
    private Label lblSaludo;

    public static void setMensaje(String texto) {
        mensaje = texto;
    }
    
    @FXML
    private void initialize() {
        lblSaludo.setText(mensaje);
    }
    
    @FXML
    private void regresar() throws IOException {
        App.setRoot("primary");
    }
}