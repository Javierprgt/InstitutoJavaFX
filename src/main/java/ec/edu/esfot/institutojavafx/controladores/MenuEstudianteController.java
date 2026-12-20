package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuEstudianteController {

    @FXML private Label lblBienvenida;
    @FXML private Label lblPerfil;

    private Usuario usuarioActual;

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario != null) {
            lblBienvenida.setText("Bienvenido, " + usuario.getUsuario());
            lblPerfil.setText("Perfil: " + usuario.getPerfil());
        }
    }

    @FXML
    private void consultarCalificaciones() {
        if (usuarioActual == null || !"ESTUDIANTE".equalsIgnoreCase(usuarioActual.getPerfil())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Acceso denegado", "Solo estudiantes pueden consultar sus notas.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ec/edu/esfot/institutojavafx/notas-view.fxml")
            );
            Parent root = loader.load();
            NotasController controller = loader.getController();
            controller.setUsuarioActual(usuarioActual);

            Stage stage = (Stage) lblBienvenida.getScene().getWindow();
            stage.setTitle("Instituto - Mis calificaciones");
            stage.setScene(new Scene(root, 680, 420));
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la consulta de notas.");
        }
    }

    @FXML
    private void cerrarSesion() {
        usuarioActual = null;
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ec/edu/esfot/institutojavafx/login-view.fxml")
            );
            Parent root = loader.load();
            Stage stage = (Stage) lblBienvenida.getScene().getWindow();
            stage.setTitle("Instituto - Inicio de sesión");
            stage.setScene(new Scene(root, 440, 320));
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo regresar al login.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}