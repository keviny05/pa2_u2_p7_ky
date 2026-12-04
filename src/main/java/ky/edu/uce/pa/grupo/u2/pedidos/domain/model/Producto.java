package ky.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
    @NamedQuery(name = "Producto.buscarPorNombre", query = "SELECT x FROM Producto x WHERE x.nombre = :nombre"),
    @NamedQuery(name = "Producto.buscarPorPrecio", query = "SELECT x FROM Producto x WHERE x.precio = :precio")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Producto.buscarPorNombreNamedNative", query = "SELECT * FROM productos x WHERE x.prod_nombre = :nombre", resultClass = Producto.class),
    @NamedNativeQuery(name = "Producto.buscarPorPrecioNamedNative", query = "SELECT * FROM productos x WHERE x.prod_precio = :precio", resultClass = Producto.class)
})

@Entity // clase administrada por jakarta persistence
@Table(name = "productos")
public class Producto {

    @Id
    @SequenceGenerator(name = "producto_seq", sequenceName = "producto_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq")
    @Column(name = "prod_id")
    private Long id;

    @Column(name = "prod_nombre")
    private String nombre;

    @Column(name = "prod_precio")
    private double precio;

    @Column(name = "prod_stock")
    private int stock;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
