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
    private TextField txtN1;

    @FXML
    private TextField txtN2;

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

            double resultado =
                    controladorModelo.sumar(
                            txtN1.getText(),
                            txtN2.getText());

            lblResultado.setText(
                    "Resultado: " + resultado);

        } catch (Exception e) {

            lblResultado.setText(
                    "Ingrese valores válidos");

        }

    }

}   

