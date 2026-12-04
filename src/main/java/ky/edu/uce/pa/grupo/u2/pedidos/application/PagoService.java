package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> buscarPorId(Long id) {
        return this.pagoRepository.read(id);
    }

    public List<Pago> buscarTodos() {
        return this.pagoRepository.readAll();
    }

    public Optional<Pago> buscarPorPedido(String pedidoId) {
        return this.pagoRepository.readByOrder(pedidoId);
    }

    public Optional<Pago> buscarPorPedidoNativo(String pedidoId) {
        return this.pagoRepository.readByOrderNative(pedidoId);
    }

    public List<Pago> buscarTodosNativo() {
        return this.pagoRepository.readAllNative();
    }

    public Optional<Pago> buscarPorPedidoNamed(String pedidoId) {
        return this.pagoRepository.readByOrderNamed(pedidoId);
    }

    public Optional<Pago> buscarPorMetodoNamed(Pago.Metodo metodo) {
        return this.pagoRepository.readByMethodNamed(metodo);
    }

    public Optional<Pago> buscarPorPedidoNamedNative(String pedidoId) {
        return this.pagoRepository.readByOrderNamedNative(pedidoId);
    }

    public Optional<Pago> buscarPorMetodoNamedNative(Pago.Metodo metodo) {
        return this.pagoRepository.readByMethodNamedNative(metodo);
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Long id) {
        this.pagoRepository.delete(id);
    }

}
