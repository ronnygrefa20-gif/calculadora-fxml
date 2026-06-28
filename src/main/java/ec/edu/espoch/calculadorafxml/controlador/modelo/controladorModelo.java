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
    private Intercalculadora acceso;

    public controladorModelo() {

        calculadora = new Calculadora();
        acceso = new Calculadoras();

    }

    public double sumar(String n1, String n2) {

        calculadora.setN1(Double.parseDouble(n1));
        calculadora.setN2(Double.parseDouble(n2));

        return acceso.sumar(calculadora);

    }


}


