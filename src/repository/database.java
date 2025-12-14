package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {

    private final String server = "localhost";
    private final String username = "postgres";
    private final String password = "";
    private final String db = "gestion_assurance";
    private final String url = ""
            +"jdbc:postgresql://" + this.server + "/" + this.db;

    private Connection conn = null;

    public Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            if (conn == null) {//Singleton c'est a dire que cette classe doit avoir une seul instance
               conn = DriverManager.getConnection(this.url, this.username, this.password);
                System.out.println("Connecté");
            }
        }  catch (Exception ex) {
            conn = null;
            System.out.println("Erreur de connexion");

        }
        return conn;
    }
}
