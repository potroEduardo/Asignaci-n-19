/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import com.mongodb.MongoException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import config.MongoClientProvider;
import dao.DaoException;
import dao.EntityNotFoundException;
import dao.IProductoDAO;
import model.Producto;
import org.bson.BsonDocument;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Laptop
 */
public class ProductoDAO implements IProductoDAO {
    
      private final MongoCollection<Producto> collection;

    public ProductoDAO() {
        
        this.collection = MongoClientProvider.getInstance()
                .getCollection("productos", Producto.class);
    }

    @Override
    public void create(Producto producto) {
        try {
          
            producto.set_id(new ObjectId());
            Instant now = Instant.now();
            producto.setCreatedAt(now);
            producto.setUpdatedAt(now);

            collection.insertOne(producto);
        } catch (MongoException e) {
          
            throw new DaoException("Error al crear el producto: " + e.getMessage(), e);
        }
    }

    @Override
    public Producto findById(ObjectId id) {
        try {
            Producto producto = collection.find(Filters.eq("_id", id)).first();
            if (producto == null) {
               
                throw new EntityNotFoundException("Producto no encontrado con id: " + id);
            }
            return producto;
        } catch (MongoException e) {
            throw new DaoException("Error al buscar producto por id: " + id, e);
        }
    }

    @Override
    public List<Producto> findAll() {
        List<Producto> productos = new ArrayList<>();
        try {
            collection.find().into(productos);
        } catch (MongoException e) {
            throw new DaoException("Error al listar todos los productos", e);
        }
        return productos;
    }

    @Override
    public void update(Producto producto) {
        if (producto.get_id() == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo para actualizar");
        }

        try {
            Bson filter = Filters.eq("_id", producto.get_id());

         
            Bson updates = Updates.combine(
                    Updates.set("nombre", producto.getNombre()),
                    Updates.set("precio", producto.getPrecio()),
                    Updates.set("stock", producto.getStock()),
                    Updates.set("proveedor", producto.getProvedor()),
                    Updates.set("categorias", producto.getCategorias()),
                    Updates.set("updatedAt", Instant.now()) 
            );

            UpdateResult result = collection.updateOne(filter, updates);

            if (result.getMatchedCount() == 0) {
                throw new EntityNotFoundException("Producto no encontrado para actualizar con id: " + producto.get_id());
            }
        } catch (MongoException e) {
            throw new DaoException("Error al actualizar el producto: " + producto.get_id(), e);
        }
    }

    @Override
    public void deleteById(ObjectId id) {
        try {
            DeleteResult result = collection.deleteOne(Filters.eq("_id", id));
            if (result.getDeletedCount() == 0) {
                throw new EntityNotFoundException("Producto no encontrado para eliminar con id: " + id);
            }
        } catch (MongoException e) {
            throw new DaoException("Error al eliminar el producto: " + id, e);
        }
    }

    @Override
    public void deleteAll() {
        try {
            collection.deleteMany(new BsonDocument());
        } catch (MongoException e) {
            throw new DaoException("Error al eliminar todos los productos", e);
        }
    }

    @Override
    public List<Producto> findByNombre(String nombre) {
        List<Producto> productos = new ArrayList<>();
        try {
            
            collection.find(Filters.eq("nombre", nombre)).into(productos);
        } catch (MongoException e) {
            throw new DaoException("Error al buscar productos por nombre: " + nombre, e);
        }
        return productos;
    }

    @Override
    public List<Producto> findByCategoria(String categoria) {
        List<Producto> productos = new ArrayList<>();
        try {
         
            collection.find(Filters.eq("categorias", categoria)).into(productos);
        } catch (MongoException e) {
            throw new DaoException("Error al buscar productos por categoría: " + categoria, e);
        }
        return productos;
    }
    
    
    

    
    
}
