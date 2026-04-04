package novas.tools;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

private class mydatabase {

    String url = "jdbc:mysql://localhost:3306/projet-dev";
    String user = "root";
    String mdp = "";
    private Connection conx ;
    static mydatabase db;
    public mydatabase() {
        try {
            conx = DriverManager.getConnection(url,user,mdp);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public mydatabase(String url, String user, String mdp) {}
}
public static  mydatabase getInstance(){
    if (db = null){
        db = new mydatabase();
    }
    return db;
}
#sangleton