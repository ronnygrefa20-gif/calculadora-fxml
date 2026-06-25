/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorafxml.modelo.datos;

import ec.edu.espoch.calculadorafxml.modelo.acceso.Intercalculadora;
import ec.edu.espoch.calculadorafxml.modelo.objeto.Calculadora;

/**
 *
 * @author Ronny G
 */
public class Calculadoras implements Intercalculadora {
    @Override
    public double sumar (Calculadora calculadora){
        return calculadora.getN1()+ calculadora.getN2();
    }
    
}
