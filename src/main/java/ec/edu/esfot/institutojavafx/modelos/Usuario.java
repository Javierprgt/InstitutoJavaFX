package ec.edu.esfot.institutojavafx.modelos;

public class Usuario {
    private int id;
    private String usuario;
    private String perfil;
    private Integer estudianteId;

    public Usuario() {
    }

    public Usuario(int id, String usuario, String perfil, Integer estudianteId) {
        this.id = id;
        this.usuario = usuario;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public Integer getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Integer estudianteId) {
        this.estudianteId = estudianteId;
    }

    public boolean esProfesor() {
        return "PROFESOR".equalsIgnoreCase(perfil);
    }

    public boolean esEstudiante() {
        return "ESTUDIANTE".equalsIgnoreCase(perfil);
    }
}
