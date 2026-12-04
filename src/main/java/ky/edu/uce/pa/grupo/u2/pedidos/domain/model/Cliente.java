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
    @NamedQuery(name = "Cliente.buscarPorEmail", query = "SELECT x FROM Cliente x WHERE x.email = :email"),
    @NamedQuery(name = "Cliente.buscarPorNombre", query = "SELECT x FROM Cliente x WHERE x.nombre = :nombre")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Cliente.buscarPorEmailNamedNative", query = "SELECT * FROM clientes x WHERE x.clie_email = :email", resultClass = Cliente.class),
    @NamedNativeQuery(name = "Cliente.buscarPorNombreNamedNative", query = "SELECT * FROM clientes x WHERE x.clie_nombre = :nombre", resultClass = Cliente.class)
})

@Entity // clase administrada por jakarta persistence
@Table(name = "clientes")
public class Cliente {

    @Id
    @SequenceGenerator(name = "cliente_seq", sequenceName = "cliente_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")
    @Column(name = "clie_id")
    private Long id;

    @Column(name = "clie_nombre")
    private String nombre;

    @Column(name = "clie_email")
    private String email;

    @Column(name = "clie_telefono")
    private String telefono;

    @Column(name = "clie_direccion")
    private String direccion;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}
