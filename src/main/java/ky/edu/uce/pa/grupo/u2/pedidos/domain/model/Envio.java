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
    @NamedQuery(name = "Envio.buscarPorNumeroGuia", query = "SELECT x FROM Envio x WHERE x.numeroGuia = :numeroGuia"),
    @NamedQuery(name = "Envio.buscarPorRepartidor", query = "SELECT x FROM Envio x WHERE x.repartidorId = :repartidorId")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Envio.buscarPorNumeroGuiaNamedNative", query = "SELECT * FROM envios x WHERE x.envv_numero_guia = :numeroGuia", resultClass = Envio.class),
    @NamedNativeQuery(name = "Envio.buscarPorRepartidorNamedNative", query = "SELECT * FROM envios x WHERE x.envv_repartidor_id = :repartidorId", resultClass = Envio.class)
})

@Entity // clase administrada por jakarta persistence
@Table(name = "envios")
public class Envio {

    @Id
    @SequenceGenerator(name = "envio_seq", sequenceName = "envio_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "envio_seq")
    @Column(name = "envv_id")
    private Long id;

    @Column(name = "envv_pedido_id")
    private String pedidoId;

    @Column(name = "envv_repartidor_id")
    private String repartidorId;

    @Column(name = "envv_numero_guia")
    private String numeroGuia;

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getRepartidorId() {
        return repartidorId;
    }

    public void setRepartidorId(String repartidorId) {
        this.repartidorId = repartidorId;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public void setNumeroGuia(String numeroGuia) {
        this.numeroGuia = numeroGuia;
    }

}
