/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_02.solucion;

public class Cliente {
    public static void main(String[] args) {
        System.out.println("--- Creando elementos de PC ---");
        GameElementFactory fabricaPC = new PCFactory();
        Character guerreroPC = fabricaPC.createWarrior();
        Weapon armaPC = fabricaPC.createWeapon();
        
        guerreroPC.attack();
        armaPC.use();

        System.out.println("\n--- Creando elementos para Movil ---");
        GameElementFactory fabricaMovil = new MobileFactory();
        Character guerreroMovil = fabricaMovil.createWarrior();
        Weapon armaMovil = fabricaMovil.createWeapon();
        
        guerreroMovil.attack();
        armaMovil.use();
    }

}
