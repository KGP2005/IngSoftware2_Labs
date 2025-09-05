/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_03.solucion;

public class Cliente {
    public static void main(String[] args) {
        System.out.println("--- Probando la solución Singleton ---");

        // Los clientes obtienen la única instancia de GameConfig
        GameSession session = new GameSession();
        NetworkManager network = new NetworkManager();
        DatabaseManager db = new DatabaseManager();

        System.out.println("\n--- Ejecutando métodos ---");
        // Todos los métodos usarán la misma configuración
        session.startSession();
        network.connect();
        db.saveData();
    }    
}
