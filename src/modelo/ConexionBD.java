/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author SALA-404
 */


import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    
    private static final String URL ="jdbc:oracle:thin:@192.168.254.215:1521:orcl";
    private static final String USER = "EDWARDO";
    private static final String PASS = "EDWARDO";

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
