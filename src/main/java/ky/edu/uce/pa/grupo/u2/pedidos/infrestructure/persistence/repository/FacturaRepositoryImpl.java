package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);
    }

    @Override
    public Optional<Factura> read(Long id) {
        Factura factura = this.entityManager.find(Factura.class, id);
        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery(
            "SELECT x FROM Factura x",
            Factura.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Factura> readByInvoiceNumber(String numeroFactura) {
        TypedQuery<Factura> query = this.entityManager.createQuery(
            "SELECT x FROM Factura x WHERE x.numeroFactura = :numeroFacturaVariable",
            Factura.class
        );

        query.setParameter("numeroFacturaVariable", numeroFactura);

        List<Factura> resultados = query.getResultList();

        Factura factura = null;
        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByInvoiceNumberNative(String numeroFactura) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM facturas x WHERE x.fact_numero_factura = :numeroFactura",
            Factura.class
        );

        query.setParameter("numeroFactura", numeroFactura);

        List<Factura> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Factura> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM facturas x",
            Factura.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Factura> readByInvoiceNumberNamed(String numeroFactura) {
        TypedQuery<Factura> query = this.entityManager.createNamedQuery("Factura.buscarPorNumeroFactura", Factura.class);
        query.setParameter("numeroFactura", numeroFactura);

        List<Factura> resultados = query.getResultList();

        Factura factura = null;
        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByOrderNamed(String pedidoId) {
        TypedQuery<Factura> query = this.entityManager.createNamedQuery("Factura.buscarPorPedido", Factura.class);
        query.setParameter("pedidoId", pedidoId);

        List<Factura> resultados = query.getResultList();

        Factura factura = null;
        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByInvoiceNumberNamedNative(String numeroFactura) {
        TypedQuery<Factura> query = this.entityManager.createNamedQuery("Factura.buscarPorNumeroFacturaNamedNative", Factura.class);
        query.setParameter("numeroFactura", numeroFactura);

        List<Factura> resultados = query.getResultList();

        Factura factura = null;
        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByOrderNamedNative(String pedidoId) {
        TypedQuery<Factura> query = this.entityManager.createNamedQuery("Factura.buscarPorPedidoNamedNative", Factura.class);
        query.setParameter("pedidoId", pedidoId);

        List<Factura> resultados = query.getResultList();

        Factura factura = null;
        if (!resultados.isEmpty()) {
            factura = resultados.get(0);
        }

        return Optional.ofNullable(factura);
    }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Long id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }

}
