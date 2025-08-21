/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio01_kgp;

/**
 *
 * @author USER
 */
public class Tesla extends VehiculoElectrico {
    private boolean autopilot;

    public Tesla(String marca, String modelo, int año, double precio, double capacidadBateria, double autonomia, boolean autopilot) {
        super(marca, modelo, año, precio, capacidadBateria, autonomia);
        this.autopilot = autopilot;
    }

    @Override
    public void cargarBateria() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void modoEcoActivar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double calcularEficiencia() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void activarAutoPilot() {
        System.out.println(marca + " " + modelo + " ha activado el piloto automatico");
    }
    
}
