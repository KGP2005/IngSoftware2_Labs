/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio01_kgp;

/**
 *
 * @author USER
 */
public class Auto extends Vehiculo {
    private int numeroPuertas;
    private String tipoTransmicion;

    public Auto(String marca, String modelo, int año, double precio, int numeroPuertas, String tipoTransmicion) {
        super(marca, modelo, año, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmicion = tipoTransmicion;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("{#Puertas: " + numeroPuertas + ", Transmicion: " + tipoTransmicion + "}");
    }
    
    public void activarAireAcondicionado(){
        System.out.println( marca + " " + modelo + " con aire acondicionado activado ");
    }
    
}
