package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.dao.AsignaturaDAO;
import ec.edu.esfot.institutojavafx.dao.EstudianteDAO;
import ec.edu.esfot.institutojavafx.dao.NotaDAO;
import ec.edu.esfot.institutojavafx.modelos.Asignatura;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class RegistrarNotaController {

    @FXML private ComboBox<Estudiante> cmbEstudiante;
    @FXML private ComboBox<Asignatura> cmbAsignatura;
    @FXML private TextField txtCalificacion;
    @FXML private Label lblResultado;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
    private final NotaDAO notaDAO = new NotaDAO();

    private Usuario usuarioActual;

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
        if (usuario == null || !"PROFESOR".equalsIgnoreCase(usuario.getPerfil())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Acceso denegado", "Solo el perfil PROFESOR puede registrar notas.");
            volver();
            return;
        }
        cargarCombos();
    }

    private void cargarCombos() {
        try {
            cmbEstudiante.setItems(FXCollections.observableArrayList(estudianteDAO.consultarEstudiantes()));
            cmbAsignatura.setItems(FXCollections.observableArrayList(asignaturaDAO.consultarAsignaturas()));
        } catch (SQLException e) {
            lblResultado.setText("Error al cargar estudiantes o asignaturas desde MySQL.");
        }
    }

    @FXML
    private void registrar() {
        if (usuarioActual == null || !"PROFESOR".equalsIgnoreCase(usuarioActual.getPerfil())) {
            lblResultado.setText("Acceso denegado: sesión inválida.");
            return;
        }

        Estudiante estudiante = cmbEstudiante.getValue();
        Asignatura asignatura = cmbAsignatura.getValue();
        String textoNota = txtCalificacion.getText() == null ? "" : txtCalificacion.getText().trim().replace(',', '.');

        if (estudiante == null) {
            lblResultado.setText("Seleccione un estudiante.");
            return;
        }
        if (asignatura == null) {
            lblResultado.setText("Seleccione una asignatura.");
            return;
        }
        if (textoNota.isEmpty()) {
            lblResultado.setText("Ingrese una calificación.");
            return;
        }

        double calificacion;
        try {
            calificacion = Double.parseDouble(textoNota);
        } catch (NumberFormatException e) {
            lblResultado.setText("La calificación debe ser un número válido.");
            return;
        }

        if (!Double.isFinite(calificacion) || calificacion < 0.0 || calificacion > 10.0) {
            lblResultado.setText("La calificación debe estar entre 0 y 10.");
            return;
        }

        try {
            boolean registrada = notaDAO.registrarNota(
                    estudiante.getId(),
                    asignatura.getId(),
                    usuarioActual.getId(),
                    calificacion
            );
            if (registrada) {
                lblResultado.setText("Calificación registrada correctamente.");
            } else {
                lblResultado.setText("No se pudo registrar la calificación.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                lblResultado.setText("Ya existe una nota registrada para este estudiante y asignatura.");
            } else {
                lblResultado.setText("Error de base de datos al registrar la nota.");
            }
        } catch (SecurityException | IllegalArgumentException e) {
            lblResultado.setText(e.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        cmbEstudiante.setValue(null);
        cmbAsignatura.setValue(null);
        txtCalificacion.clear();
        lblResultado.setText("");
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

            Stage stage = (Stage) lblResultado.getScene().getWindow();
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