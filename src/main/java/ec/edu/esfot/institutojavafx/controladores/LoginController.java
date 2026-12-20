package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.dao.UsuarioDAO;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContrasena;
    @FXML private Label lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText() == null ? "" : txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText() == null ? "" : txtContrasena.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Complete usuario y contraseña.");
            return;
        }

        try {
            Usuario autenticado = usuarioDAO.autenticar(usuario, contrasena);
            if (autenticado == null) {
                lblMensaje.setText("Credenciales incorrectas.");
                return;
            }

            lblMensaje.setText("");
            Stage stage = (Stage) txtUsuario.getScene().getWindow();

            if ("PROFESOR".equalsIgnoreCase(autenticado.getPerfil())) {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/ec/edu/esfot/institutojavafx/profesor-menu-view.fxml")
                );
                Parent root = loader.load();
                MenuProfesorController controller = loader.getController();
                controller.setUsuarioActual(autenticado);
                stage.setTitle("Instituto - Menú Profesor");
                stage.setScene(new Scene(root, 600, 380));
            } else if ("ESTUDIANTE".equalsIgnoreCase(autenticado.getPerfil())) {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/ec/edu/esfot/institutojavafx/estudiante-menu-view.fxml")
                );
                Parent root = loader.load();
                MenuEstudianteController controller = loader.getController();
                controller.setUsuarioActual(autenticado);
                stage.setTitle("Instituto - Menú Estudiante");
                stage.setScene(new Scene(root, 520, 320));
            } else {
                lblMensaje.setText("Perfil no autorizado.");
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL.");
        } catch (IOException e) {
            lblMensaje.setText("No se pudo cargar la vista solicitada.");
        }
    }

    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtContrasena.clear();
        lblMensaje.setText("");
        txtUsuario.requestFocus();
    }
}