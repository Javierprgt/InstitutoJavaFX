package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.dao.EstudianteDAO;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;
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

public class EstudiantesController {

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellido;
    @FXML private TableColumn<Estudiante, String> colCarrera;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, Double> colPromedio;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private Usuario usuarioActual;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario == null || !"PROFESOR".equalsIgnoreCase(usuario.getPerfil())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Acceso denegado", "Solo el perfil PROFESOR puede consultar estudiantes.");
            volver();
            return;
        }
        cargarEstudiantes();
    }

    @FXML
    private void cargarEstudiantes() {
        try {
            tablaEstudiantes.setItems(
                    FXCollections.observableArrayList(estudianteDAO.consultarEstudiantes())
            );
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudieron cargar los estudiantes.");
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

            Stage stage = (Stage) tablaEstudiantes.getScene().getWindow();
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