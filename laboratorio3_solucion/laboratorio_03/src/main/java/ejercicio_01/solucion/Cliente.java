/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_01.solucion;

public class Cliente {
    public static void main(String[] args) {
        Game Game1 = GameFactory.createGame("RPG");
        Game1.start();
        System.out.println("----------------------");
        Game Game2 = GameFactory.createGame("FPS");
        Game2.start();
        System.out.println("----------------------");
        Game Game3 = GameFactory.createGame("Puzzle");
        Game3.start();
    }
    
}
