package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    public Optional<Producto> buscarPorId(Long id) {
        return this.productoRepository.read(id);
    }

    public List<Producto> buscarTodos() {
        return this.productoRepository.readAll();
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByName(nombre);
    }

    public Optional<Producto> buscarPorNombreNativo(String nombre) {
        return this.productoRepository.readByNameNative(nombre);
    }

    public List<Producto> buscarTodosNativo() {
        return this.productoRepository.readAllNative();
    }

    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNameNamed(nombre);
    }

    public Optional<Producto> buscarPorPrecioNamed(Double precio) {
        return this.productoRepository.readByPriceNamed(precio);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNameNamedNative(nombre);
    }

    public Optional<Producto> buscarPorPrecioNamedNative(Double precio) {
        return this.productoRepository.readByPriceNamedNative(precio);
    }

    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Long id) {
        this.productoRepository.delete(id);
    }

}
