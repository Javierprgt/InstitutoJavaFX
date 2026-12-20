package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.dao.NotaDAO;
import ec.edu.esfot.institutojavafx.modelos.Nota;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class NotasController {

    @FXML private Label lblTitulo;
    @FXML private TableView<Nota> tablaNotas;
    @FXML private TableColumn<Nota, String> colEstudiante;
    @FXML private TableColumn<Nota, String> colAsignatura;
    @FXML private TableColumn<Nota, Double> colCalificacion;

    private final NotaDAO notaDAO = new NotaDAO();
    private Usuario usuarioActual;

    @FXML
    private void initialize() {
        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("nombreEstudiante"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("nombreAsignatura"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario == null) {
            volver();
            return;
        }
        cargarNotas();
    }

    private void cargarNotas() {
        try {
            if ("PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil())) {
                lblTitulo.setText("Consulta general de calificaciones");
                colEstudiante.setVisible(true);
                tablaNotas.setItems(FXCollections.observableArrayList(notaDAO.consultarTodasLasNotas()));
            } else if ("ESTUDIANTE".equalsIgnoreCase(usuarioActual.getPerfil())) {
                lblTitulo.setText("Mis calificaciones");
                colEstudiante.setVisible(false);
                Integer estId = usuarioActual.getEstudianteId();
                if (estId == null) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Sin perfil vinculado", "No hay estudiante asociado.");
                    return;
                }
                tablaNotas.setItems(FXCollections.observableArrayList(notaDAO.consultarNotasPorEstudiante(estId)));
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudieron cargar las calificaciones.");
        }
    }

    @FXML
    private void volver() {
        try {
            String fxml = (usuarioActual != null && "PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil()))
                    ? "profesor-menu-view.fxml"
                    : "estudiante-menu-view.fxml";
            String titulo = (usuarioActual != null && "PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil()))
                    ? "Instituto - Menú Profesor"
                    : "Instituto - Menú Estudiante";

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ec/edu/esfot/institutojavafx/" + fxml)
            );
            Parent root = loader.load();

            if ("PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil())) {
                MenuProfesorController controller = loader.getController();
                controller.setUsuarioActual(usuarioActual);
            } else {
                MenuEstudianteController controller = loader.getController();
                controller.setUsuarioActual(usuarioActual);
            }

            Stage stage = (Stage) tablaNotas.getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, 560, 360));
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo regresar al menú.");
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