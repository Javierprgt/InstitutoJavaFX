package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.dao.AsignaturaDAO;
import ec.edu.esfot.institutojavafx.modelos.Asignatura;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class AsignaturasController {

    @FXML private TableView<Asignatura> tablaAsignaturas;
    @FXML private TableColumn<Asignatura, Integer> colId;
    @FXML private TableColumn<Asignatura, String> colNombre;
    @FXML private TableColumn<Asignatura, Integer> colCreditos;

    private final AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
    private Usuario usuarioActual;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario == null || !"PROFESOR".equalsIgnoreCase(usuario.getPerfil())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Acceso denegado", "Solo el perfil PROFESOR puede consultar asignaturas.");
            volver();
            return;
        }
        cargarAsignaturas();
    }

    @FXML
    private void cargarAsignaturas() {
        try {
            tablaAsignaturas.setItems(
                    FXCollections.observableArrayList(asignaturaDAO.consultarAsignaturas())
            );
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudieron cargar las asignaturas.");
        }
    }

    @FXML
    private void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ec/edu/esfot/institutojavafx/profesor-menu-view.fxml")
            );
            Parent root = loader.load();
            MenuProfesorController controller = loader.getController();
            controller.setUsuarioActual(usuarioActual);

            Stage stage = (Stage) tablaAsignaturas.getScene().getWindow();
            stage.setTitle("Instituto - Menú Profesor");
            stage.setScene(new Scene(root, 600, 380));
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo volver al menú.");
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