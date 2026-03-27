module tp2.tp2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens tp2.tp2 to javafx.fxml;
    exports tp2.tp2;
}