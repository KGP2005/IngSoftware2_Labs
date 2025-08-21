/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.laboratorio01_kgp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */

public class GestionVehiculos {
    public static void main(String[] args) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        
        vehiculos.add(new Auto("Mazda", "3", 2025, 200, 4, "Baja"));
        vehiculos.add(new Motocicleta("Honda", "Rebel 500", 2024, 300, 500, false));
        vehiculos.add(new Tesla("Tesla", "S", 2025, 600, 2000, 800, false));
        
        System.out.println("======= INFORMACION DE VEHICULOS =======");
        for (Vehiculo v : vehiculos){
            v.mostrarInfo();
            v.encender();
            System.out.println("Precio: $ " + v.getPrecio());
            System.out.println("------------------------------------");
        }
    }
}

