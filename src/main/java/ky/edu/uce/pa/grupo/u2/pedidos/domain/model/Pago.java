package ky.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
    @NamedQuery(name = "Pago.buscarPorPedido", query = "SELECT x FROM Pago x WHERE x.pedidoId = :pedidoId"),
    @NamedQuery(name = "Pago.buscarPorMetodo", query = "SELECT x FROM Pago x WHERE x.metodo = :metodo")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Pago.buscarPorPedidoNamedNative", query = "SELECT * FROM pagos x WHERE x.pagg_pedido_id = :pedidoId", resultClass = Pago.class),
    @NamedNativeQuery(name = "Pago.buscarPorMetodoNamedNative", query = "SELECT * FROM pagos x WHERE x.pagg_metodo = :metodo", resultClass = Pago.class)
})

@Entity // clase administrada por jakarta persistence
@Table(name = "pagos")
public class Pago {

    public enum Metodo {
        TARJETA,
        TRANSFERENCIA,
        EFECTIVO
    }

    @Id
    @SequenceGenerator(name = "pago_seq", sequenceName = "pago_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pago_seq")
    @Column(name = "pagg_id")
    private Long id;

    @Column(name = "pagg_pedido_id")
    private String pedidoId;

    @Enumerated(EnumType.STRING)
    @Column(name = "pagg_metodo")
    private Metodo metodo;

    @Column(name = "pagg_monto")
    private double monto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public Metodo getMetodo() {
        return metodo;
    }

    public void setMetodo(Metodo metodo) {
        this.metodo = metodo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

}
