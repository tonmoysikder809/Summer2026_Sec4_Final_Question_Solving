module cse213.finalexam_2311978_3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens cse213.finalexam_2311978_3 to javafx.fxml, javafx.base;
    exports cse213.finalexam_2311978_3;
}