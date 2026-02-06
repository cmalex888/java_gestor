/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloGestor2;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author acamacho
 */
public class ProductosDAO {
    
    public void crearProducto(Productos productos){
        String sql = "INSERT INTO productos (Referencia, Descripcion, Unidad_medida, Valor_uni) VALUES (?, ?, ?, ?)";
     
        try (Connection conn = conexionBD.getConnection();
        PreparedStatement pstmt = conn.prepareStatement (sql)){
            
        
        pstmt.setString(1,productos.getReferencia());
        pstmt.setString(2,productos.getDescripcion());
        pstmt.setString(3,productos.getUnidad_medida());
        pstmt.setInt(4,productos.getValor_uni());
        
        pstmt.executeUpdate();
        System.out.println("Producto agregado exitosamente");
            
              
            
        }catch (SQLException e){
            e.printStackTrace();
            
        }
        
        
        
    }
    
    public List<Productos> obtenerProductos(){
        List<Productos> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM productos";
        
        try (Connection conn = conexionBD.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)){
            
            while (rs.next()){
                
                Productos productos = new Productos(
                    rs.getInt("iditem"),
                    rs.getString("Referencia"),
                    rs.getString("Descripcion"),
                    rs.getString("Unidad_medida"),
                    rs.getInt("Valor_uni")
                );
                
                lista.add(productos);                     
            }     
                    
        }catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }
    
    public void actualizarProducto(int iditem, String nuevaReferencia, String nuevaDescripcion, String nuevaUnidad_medida, int nuevoValor){
        String sql = "UPDATE productos SET Referencia = ?, Descripcion = ?, Unidad_medida = ?, Valor_uni = ? WHERE iditem = ?";
        
        try (Connection conn = conexionBD.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1,nuevaReferencia);
            pstmt.setString(2,nuevaDescripcion);
            pstmt.setString(3,nuevaUnidad_medida);
            pstmt.setInt(4,nuevoValor);
            pstmt.setInt(5,iditem);
            
            int filasActualizadas = pstmt.executeUpdate();
            
            if(filasActualizadas > 0){
                System.out.println("Producto actualizado correctamente");
                
            }else{
                System.out.println("No se encontró el producto con ID: "+iditem);
            }
            
                  
        }catch (SQLException e){
            
            e.printStackTrace();
        }
        
        
    }
    
    public void eliminarProducto(int iditem){
        
        String sql = "DELETE FROM productos WHERE iditem = ?";
        
        try (Connection conn = conexionBD.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)){
                
                pstmt.setInt(1,iditem);
                
                int filasEliminadas = pstmt.executeUpdate();
                
                if(filasEliminadas >0){
                    System.out.println("Producto eliminado correctamente");
                    
                }else{
                    System.out.println("No se encontró el producto con ID: "+iditem);
                }
            
        }catch(SQLException e){
            
            e.printStackTrace();
           
        }
      
    }
   
}
