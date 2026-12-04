package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Optional<Cliente> read(Long id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
            "SELECT x FROM Cliente x",
            Cliente.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByEmail(String email) {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
            "SELECT x FROM Cliente x WHERE x.email = :emailVariable",
            Cliente.class
        );

        query.setParameter("emailVariable", email);

        List<Cliente> resultados = query.getResultList();

        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByEmailNative(String email) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM clientes x WHERE x.clie_email = :email",
            Cliente.class
        );

        query.setParameter("email", email);

        List<Cliente> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Cliente> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM clientes x",
            Cliente.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByEmailNamed(String email) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class);
        query.setParameter("email", email);

        List<Cliente> resultados = query.getResultList();

        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNameNamed(String nombre) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        query.setParameter("nombre", nombre);

        List<Cliente> resultados = query.getResultList();

        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByEmailNamedNative(String email) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorEmailNamedNative", Cliente.class);
        query.setParameter("email", email);

        List<Cliente> resultados = query.getResultList();

        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNameNamedNative(String nombre) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorNombreNamedNative", Cliente.class);
        query.setParameter("nombre", nombre);

        List<Cliente> resultados = query.getResultList();

        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Long id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }

}
