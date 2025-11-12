/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import org.bson.types.ObjectId;
import java.time.Instant;
import java.util.List;
/**
 *
 * @author Laptop
 */
public class Producto {
       // (4) Identificador estándar: _id (ObjectId)
    private ObjectId _id;

    // (4) Campos básicos
    private String nombre;
    private Double precio; // (4) Tipos wrapper para null
    private Integer stock;  // (4) Tipos wrapper para null

    // (4) Objeto embebido
    private Provedor provedor;

    // (4) Lista
    private List<String> categorias;

    // (4) Campos de auditoría
    private Instant createdAt;
    private Instant updatedAt;

    // (4) Constructor vacío
    public Producto() {
    }

    // (4) Getters y setters para todos los campos
    // El PojoCodecProvider necesita getters y setters públicos
    // para el campo _id, aunque MongoDB lo maneje.
    public ObjectId get_id() {
        return _id;
    }

    public void set_id(ObjectId _id) {
        this._id = _id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Provedor getProvedor() {
        return provedor;
    }

    public void setProveedor(Provedor provedor) {
        this.provedor = provedor;
    }

    public List<String> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<String> categorias) {
        this.categorias = categorias;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Producto{\n" +
                "  _id=" + _id + ",\n" +
                "  nombre='" + nombre + "',\n" +
                "  precio=" + precio + ",\n" +
                "  stock=" + stock + ",\n" +
                "  proveedor=" + (provedor != null ? provedor.toString() : "null") + ",\n" +
                "  categorias=" + (categorias != null ? categorias.toString() : "null") + ",\n" +
                "  createdAt=" + createdAt + ",\n" +
                "  updatedAt=" + updatedAt + "\n" +
                '}';
    }
}
