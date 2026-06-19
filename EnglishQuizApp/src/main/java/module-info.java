module com.nhd.englishquizapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.nhd.englishquizapp to javafx.fxml;
    exports com.nhd.englishquizapp;
}
