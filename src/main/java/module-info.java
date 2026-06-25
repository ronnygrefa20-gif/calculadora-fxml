module ec.edu.espoch.calculadorafxml {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.calculadorafxml to javafx.fxml;
    exports ec.edu.espoch.calculadorafxml;
}
