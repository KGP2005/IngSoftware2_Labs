/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_01.solucion;

public class PuzzleFactory extends GameFactory{

    @Override
    public Game MetodoFabrica() {
      return new PuzzleGame();  
    }
}
