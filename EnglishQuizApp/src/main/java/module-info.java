module com.nhd.englishquizapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;

    opens com.nhd.englishquizapp to javafx.fxml;
    exports com.nhd.englishquizapp;
}
