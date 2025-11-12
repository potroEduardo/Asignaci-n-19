/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pojosmongodb;

import dao.DaoException;
import dao.EntityNotFoundException;
import dao.IProductoDAO;
import dao.ProductoDAO;
import java.util.Arrays;
import java.util.List;
import model.Producto;
import model.Provedor;
import org.bson.types.ObjectId;

/**
 *
 * @author Laptop
 */
public class PojosMongoDB {

    public static void main(String[] args) {
       
         System.out.println("Iniciando aplicación de prueba CRUD de ProductosDB...");

  
        IProductoDAO productoDAO = new ProductoDAO();

        ObjectId idProductoPrueba = null;

        try {
         
            System.out.println("\n--- Limpiando colección ---");
            productoDAO.deleteAll();
            System.out.println("Colección 'productos' limpiada.");

   
            System.out.println("\n--- 1. CREATE ---");
            Provedor prov = new Provedor("Proveedor A", "contacto@proveedora.com", "México");
            Producto p1 = new Producto();
            p1.setNombre("Laptop Pro 15");
            p1.setPrecio(25000.50);
            p1.setStock(15);
            p1.setProveedor(prov);
            p1.setCategorias(Arrays.asList("Electrónica", "Computación"));

            productoDAO.create(p1);
            idProductoPrueba = p1.get_id(); 
            System.out.println("Producto Creado:");
            System.out.println(p1);


            System.out.println("\n--- 2. READ BY ID ---");
            Producto encontrado = productoDAO.findById(idProductoPrueba);
            System.out.println("Producto Encontrado por ID (" + idProductoPrueba + "):");
            System.out.println(encontrado);


            System.out.println("\n--- 3. UPDATE ---");
            encontrado.setPrecio(24500.00); 
            encontrado.setStock(12);    
            encontrado.getCategorias().add("Oferta");
            productoDAO.update(encontrado);
            System.out.println("Producto Actualizado. Verificando cambios:");
            Producto actualizado = productoDAO.findById(idProductoPrueba);
            System.out.println(actualizado);

    
            System.out.println("\n--- 4. FIND ALL ---");
       
            Provedor provB = new Provedor("TechDist", "ventas@techdist.com", "EEUU");
            Producto p2 = new Producto();
            p2.setNombre("Teclado Mecánico");
            p2.setPrecio(1800.0);
            p2.setStock(50);
            p2.setProveedor(provB);
            p2.setCategorias(Arrays.asList("Accesorios", "Computación", "Gaming"));
            productoDAO.create(p2);
            System.out.println("Se agregó un segundo producto.");

            List<Producto> todos = productoDAO.findAll();
            System.out.println("Listado de todos los productos (" + todos.size() + "):");
            for (Producto p : todos) {
                System.out.println("  -> " + p.getNombre() + " (Stock: " + p.getStock() + ")");
            }

         
            System.out.println("\n--- 5. CUSTOM FIND (findByCategoria) ---");
            List<Producto> computacion = productoDAO.findByCategoria("Computación");
            System.out.println("Productos en 'Computación' (" + computacion.size() + "):");
            computacion.forEach(p -> System.out.println("  -> " + p.getNombre()));


            System.out.println("\n--- 6. DELETE BY ID ---");
            System.out.println("Eliminando producto: " + idProductoPrueba);
            productoDAO.deleteById(idProductoPrueba);
            System.out.println("Producto eliminado.");

            System.out.println("\n--- 7. VERIFICACIÓN FINAL ---");
            List<Producto> restantes = productoDAO.findAll();
            System.out.println("Productos restantes (" + restantes.size() + "):");
            restantes.forEach(p -> System.out.println("  -> " + p.getNombre()));


            System.out.println("\n--- 8. PRUEBA EntityNotFoundException ---");
            try {
                productoDAO.findById(idProductoPrueba); 
            } catch (EntityNotFoundException e) {
                System.out.println("Prueba exitosa. Capturado: " + e.getMessage());
            }

        } catch (DaoException e) {
  
            System.err.println("Ha ocurrido un error en la capa DAO:");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Ha ocurrido un error inesperado:");
            e.printStackTrace();
        }
    }
        
    }

