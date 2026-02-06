/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloGestor2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author acamacho
 */
public class conexionBD {
    
    private static final String URL = "jdbc:mysql://localhost:3306/gestor"; 
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "Kalenatic32*";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
    
    
    
    
    
    
    
}
