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

public class MenuProfesorController {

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

    private boolean validarProfesor() {
        if (usuarioActual == null || !"PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Acceso denegado", "Se requiere perfil PROFESOR.");
            return false;
        }
        return true;
    }

    @FXML
    private void abrirEstudiantes() {
        if (!validarProfesor()) return;
        abrirVista("estudiantes-view.fxml", "Instituto - Estudiantes", 760, 440, true);
    }

    @FXML
    private void abrirAsignaturas() {
        if (!validarProfesor()) return;
        abrirVista("asignaturas-view.fxml", "Instituto - Asignaturas", 620, 420, true);
    }

    @FXML
    private void abrirRegistrarNota() {
        if (!validarProfesor()) return;
        abrirVista("registrar-nota-view.fxml", "Instituto - Registrar calificación", 560, 380, true);
    }

    @FXML
    private void abrirNotas() {
        if (!validarProfesor()) return;
        abrirVista("notas-view.fxml", "Instituto - Consulta general de notas", 740, 440, false);
    }

    private void abrirVista(String fxml, String titulo, double ancho, double alto, boolean esControladorConUsuario) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ec/edu/esfot/institutojavafx/" + fxml)
            );
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof EstudiantesController ec) {
                ec.setUsuarioActual(usuarioActual);
            } else if (controller instanceof AsignaturasController ac) {
                ac.setUsuarioActual(usuarioActual);
            } else if (controller instanceof RegistrarNotaController rc) {
                rc.setUsuarioActual(usuarioActual);
            } else if (controller instanceof NotasController nc) {
                nc.setUsuarioActual(usuarioActual);
            }

            Stage stage = (Stage) lblBienvenida.getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, ancho, alto));
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir " + fxml);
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