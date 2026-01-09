/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

/**
 *
 * @author Juan
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BD {

    // Si tu MySQL es local y puerto estándar:
    private static final String URL =
            "jdbc:mysql://localhost:3306/smartocupation"
            + "?useSSL=false"
            + "&serverTimezone=Europe/Madrid"
            + "&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    private static final String PASS = "Juanrguez10.";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    } 
}
    

