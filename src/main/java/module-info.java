module ec.edu.esfot.instituto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ec.edu.esfot.institutojavafx to javafx.fxml;
    opens ec.edu.esfot.institutojavafx.controladores to javafx.fxml;
    opens ec.edu.esfot.institutojavafx.modelos to javafx.base;

    exports ec.edu.esfot.institutojavafx;
    exports ec.edu.esfot.institutojavafx.controladores;
    exports ec.edu.esfot.institutojavafx.modelos;
}