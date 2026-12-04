package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepository facturaRepository;

    public void guardar(Factura factura) {
        this.facturaRepository.create(factura);
    }

    public Optional<Factura> buscarPorId(Long id) {
        return this.facturaRepository.read(id);
    }

    public List<Factura> buscarTodos() {
        return this.facturaRepository.readAll();
    }

    public Optional<Factura> buscarPorNumeroFactura(String numeroFactura) {
        return this.facturaRepository.readByInvoiceNumber(numeroFactura);
    }

    public Optional<Factura> buscarPorNumeroFacturaNativo(String numeroFactura) {
        return this.facturaRepository.readByInvoiceNumberNative(numeroFactura);
    }

    public List<Factura> buscarTodosNativo() {
        return this.facturaRepository.readAllNative();
    }

    public Optional<Factura> buscarPorNumeroFacturaNamed(String numeroFactura) {
        return this.facturaRepository.readByInvoiceNumberNamed(numeroFactura);
    }

    public Optional<Factura> buscarPorPedidoNamed(String pedidoId) {
        return this.facturaRepository.readByOrderNamed(pedidoId);
    }

    public Optional<Factura> buscarPorNumeroFacturaNamedNative(String numeroFactura) {
        return this.facturaRepository.readByInvoiceNumberNamedNative(numeroFactura);
    }

    public Optional<Factura> buscarPorPedidoNamedNative(String pedidoId) {
        return this.facturaRepository.readByOrderNamedNative(pedidoId);
    }

    public void actualizar(Factura factura) {
        this.facturaRepository.update(factura);
    }

    public void eliminar(Long id) {
        this.facturaRepository.delete(id);
    }

}
