package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Long id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager.createQuery(
            "SELECT x FROM Producto x",
            Producto.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Producto> readByName(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createQuery(
            "SELECT x FROM Producto x WHERE x.nombre = :nombreVariable",
            Producto.class
        );

        query.setParameter("nombreVariable", nombre);

        List<Producto> resultados = query.getResultList();

        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNameNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM productos x WHERE x.prod_nombre = :nombre",
            Producto.class
        );

        query.setParameter("nombre", nombre);

        List<Producto> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Producto> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM productos x",
            Producto.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        query.setParameter("nombre", nombre);

        List<Producto> resultados = query.getResultList();

        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByPriceNamed(Double precio) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorPrecio", Producto.class);
        query.setParameter("precio", precio);

        List<Producto> resultados = query.getResultList();

        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative", Producto.class);
        query.setParameter("nombre", nombre);

        List<Producto> resultados = query.getResultList();

        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByPriceNamedNative(Double precio) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorPrecioNamedNative", Producto.class);
        query.setParameter("precio", precio);

        List<Producto> resultados = query.getResultList();

        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Long id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

}
