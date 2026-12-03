package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    //Create
    public void create(Factura factura);

    //Read por Id
    public Optional<Factura> read(Long id);

    //Read todos
    public List<Factura> readAll();

    //Read por numeroFactura (JPQL)
    public Optional<Factura> readByInvoiceNumber(String numeroFactura);

    //Read por campo (Native Query)
    public Optional<Factura> readByInvoiceNumberNative(String numeroFactura);

    //Read todos (Native Query)
    public List<Factura> readAllNative();

    //Update
    public void update(Factura factura);

    //Delete
    public void delete(Long id);

}
