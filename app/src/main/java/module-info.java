module drive_tracker.app {
    requires javafx.controls;
    requires javafx.fxml;

    requires drive_tracker.core;


    opens drive_tracker.app to javafx.fxml;
    exports drive_tracker.app;
}