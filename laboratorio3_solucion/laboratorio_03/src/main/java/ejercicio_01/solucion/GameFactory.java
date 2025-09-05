/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_01.solucion;

public abstract class GameFactory {
    public GameFactory(){
    }
    public abstract Game MetodoFabrica();
    public static Game createGame(String type) {
        Game game = null;
        if (type.equals("RPG")) {
            game = new RPGFactory().MetodoFabrica();
        } else if (type.equals("FPS")) {
            game = new FPSFactory().MetodoFabrica();
        } else if (type.equals("Puzzle")){
            game = new PuzzleFactory().MetodoFabrica();
        }
        return game;
    }
}
