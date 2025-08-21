/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio01_kgp;

/**
 *
 * @author USER
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private boolean tieneSidecar;

    public Motocicleta(String marca, String modelo, int año, double precio, int cilindrada, boolean tieneSidecar) {
        super(marca, modelo, año, precio);
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("{Cilindrada: " + cilindrada + ", Sidecar?: " + tieneSidecar + "}");
    }

    
    public void hacerCaballito() {
        System.out.println(marca + " " + modelo + " haciendo caballito! ");
    }

}
