package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    @Override
    public Optional<Pago> read(Long id) {
        Pago pago = this.entityManager.find(Pago.class, id);
        return Optional.ofNullable(pago);
    }

    @Override
    public List<Pago> readAll() {
        TypedQuery<Pago> query = this.entityManager.createQuery(
            "SELECT x FROM Pago x",
            Pago.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Pago> readByOrder(String pedidoId) {
        TypedQuery<Pago> query = this.entityManager.createQuery(
            "SELECT x FROM Pago x WHERE x.pedidoId = :pedidoIdVariable",
            Pago.class
        );

        query.setParameter("pedidoIdVariable", pedidoId);

        List<Pago> resultados = query.getResultList();

        Pago pago = null;
        if (!resultados.isEmpty()) {
            pago = resultados.get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByOrderNative(String pedidoId) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM pagos x WHERE x.pagg_pedido_id = :pedidoId",
            Pago.class
        );

        query.setParameter("pedidoId", pedidoId);

        List<Pago> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Pago> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM pagos x",
            Pago.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Pago> readByOrderNamed(String pedidoId) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorPedido", Pago.class);
        query.setParameter("pedidoId", pedidoId);

        List<Pago> resultados = query.getResultList();

        Pago pago = null;
        if (!resultados.isEmpty()) {
            pago = resultados.get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByMethodNamed(Pago.Metodo metodo) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorMetodo", Pago.class);
        query.setParameter("metodo", metodo);

        List<Pago> resultados = query.getResultList();

        Pago pago = null;
        if (!resultados.isEmpty()) {
            pago = resultados.get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByOrderNamedNative(String pedidoId) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorPedidoNamedNative", Pago.class);
        query.setParameter("pedidoId", pedidoId);

        List<Pago> resultados = query.getResultList();

        Pago pago = null;
        if (!resultados.isEmpty()) {
            pago = resultados.get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByMethodNamedNative(Pago.Metodo metodo) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorMetodoNamedNative", Pago.class);
        query.setParameter("metodo", metodo.name());

        List<Pago> resultados = query.getResultList();

        Pago pago = null;
        if (!resultados.isEmpty()) {
            pago = resultados.get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    @Override
    public void delete(Long id) {
        Optional<Pago> pago = this.read(id);
        pago.ifPresent(this.entityManager::remove);
    }

}
