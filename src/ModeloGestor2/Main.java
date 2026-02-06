/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ModeloGestor2;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author acamacho
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner scanner = new Scanner(System.in);
        
        ProductosDAO productosDAO = new ProductosDAO();
        
        while(true){
            System.out.println("\n=== CRUD de productos ===");
            System.out.println("1.Agregar producto");
            System.out.println("2.Listar productos");
            System.out.println("3.Actualizar productos");
            System.out.println("4.Eliminar producto");
            System.out.println("5.Salir");
            System.out.println("Seleccione una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion){
                case 1:
                    System.out.println("Ingrese la referencia del producto");
                    String referencia = scanner.nextLine();
                    
                    System.out.println("Ingrese la descripción del producto");
                    String descripcion = scanner.nextLine();
                    
                    System.out.println("Ingrese la unidad de medida del producto");
                    String unidad_medida = scanner.nextLine();
                    
                    System.out.println("Ingrese el valor del producto");
                    int valor_uni = scanner.nextInt();
                    
                    Productos nuevoProducto = new Productos(0, referencia, descripcion, unidad_medida, valor_uni);
                    productosDAO.crearProducto(nuevoProducto);
                    break;
                    
                case 2:
                     List<Productos> productos = productosDAO.obtenerProductos();
                     System.out.println("\n === Lista de productos === ");
                     
                     for (Productos a : productos){
                         System.out.println(a);
                     }
                     break;
                     
                     
                     
                 case 3:
                    
                    System.out.print("Ingrese el ID del producto a actualizar: ");
                    int iditem = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Ingrese la nueva referencia: ");
                    String nuevaReferencia = scanner.nextLine();
                    
                    System.out.print("Ingrese la nueva descrición: ");
                    String nuevaDescripcion = scanner.nextLine();
                    
                    System.out.print("Ingrese la nueva unidad de medida ");
                    String nuevaUnidad_medida = scanner.nextLine();
                    
                    System.out.print("Ingrese el nuevo valor o precio: ");
                    int nuevoValor = scanner.nextInt();
                    
                    productosDAO.actualizarProducto(iditem, nuevaReferencia, nuevaDescripcion, nuevaUnidad_medida, nuevoValor);
                    break;
                    
                    
                    
                 case 4:
                    System.out.print("Ingrese el ID del producto a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    productosDAO.eliminarProducto(idEliminar);
                    break;
                
                    
                case 5:
                    System.out.println("Saliendo del sistema...");
                    scanner.close();
                    return;

                default:
                    System.out.println("⚠️ Opción no válida, intente nuevamente.");    
                    
                     
            }
                  
        }
    
    }
    
}
