package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Envio;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    @Override
    public Optional<Envio> read(Long id) {
        Envio envio = this.entityManager.find(Envio.class, id);
        return Optional.ofNullable(envio);
    }

    @Override
    public List<Envio> readAll() {
        TypedQuery<Envio> query = this.entityManager.createQuery(
            "SELECT x FROM Envio x",
            Envio.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Envio> readByGuideNumber(String numeroGuia) {
        TypedQuery<Envio> query = this.entityManager.createQuery(
            "SELECT x FROM Envio x WHERE x.numeroGuia = :numeroGuiaVariable",
            Envio.class
        );

        query.setParameter("numeroGuiaVariable", numeroGuia);

        List<Envio> resultados = query.getResultList();

        Envio envio = null;
        if (!resultados.isEmpty()) {
            envio = resultados.get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByGuideNumberNative(String numeroGuia) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM envios x WHERE x.envv_numero_guia = :numeroGuia",
            Envio.class
        );

        query.setParameter("numeroGuia", numeroGuia);

        List<Envio> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Envio> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM envios x",
            Envio.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Envio> readByGuideNumberNamed(String numeroGuia) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorNumeroGuia", Envio.class);
        query.setParameter("numeroGuia", numeroGuia);

        List<Envio> resultados = query.getResultList();

        Envio envio = null;
        if (!resultados.isEmpty()) {
            envio = resultados.get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByDeliveryManNamed(String repartidorId) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorRepartidor", Envio.class);
        query.setParameter("repartidorId", repartidorId);

        List<Envio> resultados = query.getResultList();

        Envio envio = null;
        if (!resultados.isEmpty()) {
            envio = resultados.get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByGuideNumberNamedNative(String numeroGuia) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorNumeroGuiaNamedNative", Envio.class);
        query.setParameter("numeroGuia", numeroGuia);

        List<Envio> resultados = query.getResultList();

        Envio envio = null;
        if (!resultados.isEmpty()) {
            envio = resultados.get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByDeliveryManNamedNative(String repartidorId) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorRepartidorNamedNative", Envio.class);
        query.setParameter("repartidorId", repartidorId);

        List<Envio> resultados = query.getResultList();

        Envio envio = null;
        if (!resultados.isEmpty()) {
            envio = resultados.get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    @Override
    public void delete(Long id) {
        Optional<Envio> envio = this.read(id);
        envio.ifPresent(this.entityManager::remove);
    }

}
