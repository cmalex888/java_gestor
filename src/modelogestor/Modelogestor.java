/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modelogestor;


//importación de librerias
import java.sql.*;
import java.util.logging.Logger;
import java.util.logging.Level;
/**
 *
 * @author acamacho
 */
//Definición clase principal
public class Modelogestor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws SQLException {
        // TODO code application logic here
    

    //Credenciales de acceso
    String usuario = "root"; //usuario de msql
    String contrasena = "Kalenatic32*"; //contraseña de msql
    String url = "jdbc:mysql://localhost:3306/gestor"; //url a base de datos

    //Variables necesarias para la conexión
    Connection conexion; //Objeto que representa la conexión de la base de datos
    Statement statement; //Objeto para ejecutar sentencias
    ResultSet rs; //Objeto para almacenar los resultado de una consulta SQL

     
 

try {
    //Cargar el controlador jdbc de mysql en tiepo de ejecución
    Class.forName("com.mysql.cj.jdbc.Driver");
       

} catch (ClassNotFoundException ex){
    
        //Registrar un mensaje de error si el Drive no se encuentra.
    
        Logger.getLogger(Modelogestor.class.getName()).log(Level.SEVERE, null,ex); 
    
}

//Mensaje en consola que el Drive se cargó correctamente

System.out.println("Driver cargado correctamente");



try {
    
    //Establece conexión con base de datos usando las credenciales
    conexion = DriverManager.getConnection(url, usuario, contrasena);
    
    //Crea el objeto Statement para ejecutar consultas SQL
    statement = conexion.createStatement();
    
    //Ejecuta una sentencia SQL para insertar un nuevo registro en la tabal productos
    
    statement.executeUpdate("INSERT INTO productos (Referencia, Descripcion, Unidad_medida,Valor_uni) VALUES ('0485', 'Cerostress', 'Lt', '85000')");
    
    //Ejecuta consulta SQL para obtener todos los registros de la tabla productos
    
    rs = statement.executeQuery("SELECT * FROM productos");
            
    // Mueve el cursor del Resultset al primer resultado.
    
    rs.next();
    
    //iterar entre los resultados de la consulta y mosrarlos en la consola
    do {
        System.out.println(rs.getInt("iditem")+ " : " + rs.getString("Referencia")+ " : " + rs.getString("Descripcion")+ " : " + rs.getString("Unidad_medida")+ " : " + rs.getInt("Valor_uni"));
        
                
    }while (rs.next()); //Continua recorriendo el resultset mientras haya más registros
    
     
    
} catch (SQLException sQLException){
    //Registra un mensaje de error si ocurre un problema en la ejecución de la consulta
    Logger.getLogger(Modelogestor.class.getName()).log(Level.SEVERE, null, sQLException);
}

   
    }
 
    
}
