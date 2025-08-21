/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.laboratorio01_kgp;
/**
 *
 * @author USER
 */
public class Laboratorio01_KGP {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Vehiculo v1 = new Vehiculo("Mercedes", "M1", 2001, 13.3);
        v1.mostrarInfo();
        v1.encender();
        
        
        Auto auto1 = new Auto("Mazda", "3", 2025, 200, 4, "Baja");
        auto1.mostrarInfo();
        auto1.encender();
        auto1.activarAireAcondicionado();
        
        Motocicleta moto1 = new Motocicleta("Honda", "Rebel 500", 2024, 300, 500, false);
        moto1.mostrarInfo();
        moto1.encender();
        moto1.hacerCaballito();
        
        Tesla tesla1 = new Tesla("Tesla", "S", 2025, 600, 2000, 800, false);
        tesla1.mostrarInfo();
        tesla1.encender();
        tesla1.activarAutoPilot();
    }
}
