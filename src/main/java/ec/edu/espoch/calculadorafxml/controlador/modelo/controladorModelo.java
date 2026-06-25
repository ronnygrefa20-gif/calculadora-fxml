/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorafxml.controlador.modelo;

import ec.edu.espoch.calculadorafxml.modelo.acceso.Intercalculadora;
import ec.edu.espoch.calculadorafxml.modelo.datos.Calculadoras;
import ec.edu.espoch.calculadorafxml.modelo.objeto.Calculadora;



public class controladorModelo {
    
 private Calculadora calculadora;
private Intercalculadora operaciones;

    public controladorModelo(Intercalculadora operaciones) {
        calculadora = new Calculadora();
        this.operaciones = operaciones;
    }



    public controladorModelo() {

        calculadora = new Calculadora();
        operaciones = new Calculadoras();

    }

    public double sumar(String n1, String n2) {

        double num1 = Double.parseDouble(n1);
        double num2 = Double.parseDouble(n2);

        calculadora.setN1(num1);
        calculadora.setN2(num2);

        return operaciones.sumar(calculadora);
    }

}


