/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio01_kgp;

/**
 *
 * @author USER
 */
public abstract class VehiculoElectrico extends Vehiculo {
    protected double capacidadBateria;
    protected double autonomia;

    public VehiculoElectrico(String marca, String modelo, int año, double precio, double capacidadBateria, double autonomia) {
        super(marca, modelo, año, precio);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("{Capacidad-Bateria(kWh): " + capacidadBateria + ", Autonomia(km): " + autonomia + "}");
    }
    
    public abstract void cargarBateria();
    
    public abstract void modoEcoActivar();
    
    public abstract double calcularEficiencia();
    
    
}