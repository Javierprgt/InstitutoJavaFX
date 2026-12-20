# Sistema Académico Instituto (JavaFX + MySQL)

**Estudiante:** Javier Pinargote  
**Asignatura:** Programación Orientada a Objetos — ESFOT (EPN)

## Descripción
Aplicación de escritorio para la gestión académica del sistema **Instituto**, evolucionada desde la versión de consola a una interfaz gráfica en **JavaFX 21** con **FXML**, **Scene Builder**, **Maven**, **JDBC** y **MySQL**[cite: 2, 7]. Permite la autenticación de usuarios con roles diferenciados (`ESTUDIANTE` y `PROFESOR`), consulta de información académica y registro validado de calificaciones[cite: 2, 3, 4].

## Tecnologías utilizadas
* Java 21[cite: 2]
* JavaFX 21 (FXML) y Gluon Scene Builder[cite: 2]
* Apache Maven[cite: 2]
* JDBC (`mysql-connector-j`)[cite: 2]
* MySQL / phpMyAdmin[cite: 2]
* IntelliJ IDEA[cite: 2]
* Git y GitHub[cite: 2]

## Arquitectura del proyecto
El flujo de la aplicación separa presentación, lógica y acceso a datos:  
**Usuario → FXML → Controladores JavaFX → DAO → Conexión JDBC → MySQL**[cite: 5]

```text
InstitutoJavaFX/
├── pom.xml
├── README.md
├── .gitignore
├── sql/
│   └── instituto.sql
├── capturas/
└── src/main/
    ├── java/
    │   ├── module-info.java
    │   └── ec/edu/esfot/institutojavafx/
    │       ├── HelloApplication.java
    │       ├── Launcher.java
    │       ├── conexiones/
    │       │   └── conectorMysql.java
    │       ├── modelos/
    │       │   ├── Estudiante.java
    │       │   ├── Asignatura.java
    │       │   ├── Usuario.java
    │       │   └── Nota.java
    │       ├── dao/
    │       │   ├── EstudianteDAO.java
    │       │   ├── AsignaturaDAO.java
    │       │   ├── UsuarioDAO.java
    │       │   └── NotaDAO.java
    │       └── controladores/
    │           ├── LoginController.java
    │           ├── MenuEstudianteController.java
    │           ├── MenuProfesorController.java
    │           ├── EstudiantesController.java
    │           ├── AsignaturasController.java
    │           ├── RegistrarNotaController.java
    │           └── NotasController.java
    └── resources/ec/edu/esfot/institutojavafx/
        ├── login-view.fxml
        ├── estudiante-menu-view.fxml
        ├── profesor-menu-view.fxml
        ├── estudiantes-view.fxml
        ├── asignaturas-view.fxml

```



        ├── registrar-nota-view.fxml
        └── notas-view.fxml
