/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_03.solucion;

public class GameConfig {
    // Instancia estática y volátil para garantizar la visibilidad en todos los hilos
    private static volatile GameConfig instance;

    // Campos de configuración
    private String databaseUrl;
    private boolean debugMode;
    private int maxPlayers;
    
    // El constructor privado evita que la clase se instancie desde fuera
    private GameConfig() {
        this.databaseUrl = "jdbc:mysql://localhost:3306/gamedb";
        this.debugMode = false;
        this.maxPlayers = 100;
    }

    // Método estático público para obtener la única instancia
    public static GameConfig getInstance() {
        // Primera verificación para evitar la sobrecarga de la sincronización
        if (instance == null) {
            // Sincronización para asegurar la seguridad de hilos
            synchronized (GameConfig.class) {
                // Segunda verificación en caso de que múltiples hilos pasen la primera
                if (instance == null) {
                    instance = new GameConfig();
                }
            }
        }
        return instance;
    }
    
    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public void setDatabaseUrl(String url) {
        this.databaseUrl = url;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    public void setDebugMode(boolean debug) {
        this.debugMode = debug;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int max) {
        this.maxPlayers = max;
    }
}
