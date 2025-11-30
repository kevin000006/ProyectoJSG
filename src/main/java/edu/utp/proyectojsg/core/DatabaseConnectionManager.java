package edu.utp.proyectojsg.core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class DatabaseConnectionManager {
    
    // 1. Instancia estática de la propia clase (el Singleton)
    private static DatabaseConnectionManager instance;

    // 2. La conexión JDBC que se mantendrá
    private Connection connection;

    // 3. Constructor privado para evitar instanciación externa
    private DatabaseConnectionManager() {
       
    }

    // 4. Método estático público para obtener la única instancia (el 'punto de acceso' al Singleton)
    public static synchronized DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }
    
    // 5. Método para obtener una conexión activa
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            System.out.println("Estableciendo nueva conexión a la base de datos...");
            connection = DriverManager.getConnection(
                    BbConfig.CONNECTION_STRING,
                    BbConfig.DB_USER,
                    BbConfig.DB_PASSWORD
                );
            // Deshabilitar auto-commit para manejar transacciones manualmente
            connection.setAutoCommit(true); 
            System.out.println("Conexión a la base de datos establecida exitosamente.");
        }
        return connection;
    }
    
     // 6. Método para cerrar la conexión (importante al cerrar la aplicación)
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión a la base de datos cerrada.");
            } catch (SQLException ex) {
                Logger.getLogger(DatabaseConnectionManager.class.getName()).log(Level.SEVERE, "Error al cerrar la conexión a la base de datos.", ex);
            }
        }
    }
    
}
