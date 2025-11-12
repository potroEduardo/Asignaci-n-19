/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Producto;
import org.bson.types.ObjectId;

import java.util.List;

/**
 *
 * @author Laptop
 */
public interface IProductoDAO {
    void create(Producto producto);

    Producto findById(ObjectId id);

    List<Producto> findAll();

    void update(Producto producto);

    void deleteById(ObjectId id);

    void deleteAll();

    List<Producto> findByNombre(String nombre);

    List<Producto> findByCategoria(String categoria);
}
