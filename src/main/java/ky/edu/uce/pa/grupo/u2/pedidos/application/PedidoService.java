package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepoitory;

    public void guardar(Pedido pedido) {
        this.pedidoRepoitory.create(pedido);
    }

    public Optional<Pedido> buscarPorId(String id) {
        return this.pedidoRepoitory.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepoitory.readByNumber(numero);
    }

    @MedirTiempo 
    public List<Pedido> buscarTodos() {
        return this.pedidoRepoitory.readAll();
    }

    @MedirTiempo
    public Optional<Pedido> buscarPorNumeroNativo(String numero) {
        return this.pedidoRepoitory.readByNumberNative(numero);
    }

    public List<Pedido> buscarTodosNativo() {
        return this.pedidoRepoitory.readAllNative();
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepoitory.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductoNamed(String numero) {
        return this.pedidoRepoitory.readByProductNamed(numero);
    }
    
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepoitory.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepoitory.readByProductNamedNative(producto);
    }

    
    public Optional<Pedido> buscarPorNumeroCriteria(String numero) {
        return this.pedidoRepoitory.ReadByNumberCriteria(numero);
    }

    public List<Pedido> buscarTodosCriteria(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepoitory.ReadAllFilter(numero, producto, precioMinimo);
    }
    

    public void actualizar(Pedido pedido) {
        this.pedidoRepoitory.update(pedido);
    }

    public void eliminar(String id) {
        this.pedidoRepoitory.delete(id);
    }
}