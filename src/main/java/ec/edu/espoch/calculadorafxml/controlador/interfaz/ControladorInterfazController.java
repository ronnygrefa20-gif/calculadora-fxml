/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.espoch.calculadorafxml.controlador.interfaz;

import ec.edu.espoch.calculadorafxml.controlador.modelo.controladorModelo;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class ControladorInterfazController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
     
      @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    private controladorModelo controladorModelo;

    @FXML
    public void initialize() {

        controladorModelo = new controladorModelo();

    }

    @FXML
    private void sumar() {

        try {

            double resultado = controladorModelo.sumar(
                    txtNumero1.getText(),
                    txtNumero2.getText());

            lblResultado.setText(String.valueOf(resultado));

        } catch (Exception e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");

            alerta.setHeaderText(null);

            alerta.setContentText("Ingrese solamente números.");

            alerta.showAndWait();

        }

    }

}   

