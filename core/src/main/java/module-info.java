module drive_tracker.core {
    requires java.sql;

    exports drive_tracker.core.structure;
    exports drive_tracker.core.db;
    exports drive_tracker.core.logic;
}