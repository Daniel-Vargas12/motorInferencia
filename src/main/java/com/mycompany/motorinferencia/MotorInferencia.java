/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorinferencia;
import controlador.ControladorInferencia;
import vista.Vista;
/**
 *
 * @author joanv
 */
public class MotorInferencia {

    public static void main(String[] args) {
        Vista vista = new Vista();
        ControladorInferencia controlador = new ControladorInferencia(vista);
        controlador.iniciar();
    }
}
