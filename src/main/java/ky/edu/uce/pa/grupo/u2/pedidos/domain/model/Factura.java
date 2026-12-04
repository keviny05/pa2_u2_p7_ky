package ky.edu.uce.pa.grupo.u2.pedidos.domain.model;

import java.time.LocalDateTime;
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
    @NamedQuery(name = "Factura.buscarPorNumeroFactura", query = "SELECT x FROM Factura x WHERE x.numeroFactura = :numeroFactura"),
    @NamedQuery(name = "Factura.buscarPorPedido", query = "SELECT x FROM Factura x WHERE x.pedidoId = :pedidoId")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Factura.buscarPorNumeroFacturaNamedNative", query = "SELECT * FROM facturas x WHERE x.fact_numero_factura = :numeroFactura", resultClass = Factura.class),
    @NamedNativeQuery(name = "Factura.buscarPorPedidoNamedNative", query = "SELECT * FROM facturas x WHERE x.fact_pedido_id = :pedidoId", resultClass = Factura.class)
})

@Entity // clase administrada por jakarta persistence
@Table(name = "facturas")
public class Factura {

    @Id
    @SequenceGenerator(name = "factura_seq", sequenceName = "factura_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_seq")
    @Column(name = "fact_id")
    private Long id;

    @Column(name = "fact_pedido_id")
    private String pedidoId;

    @Column(name = "fact_numero_factura")
    private String numeroFactura;

    @Column(name = "fact_fecha_emision")
    private LocalDateTime fechaEmision;

    @Column(name = "fact_total")
    private double total;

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

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

}
