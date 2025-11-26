module matus {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens matus to javafx.fxml;

    exports matus;
}
