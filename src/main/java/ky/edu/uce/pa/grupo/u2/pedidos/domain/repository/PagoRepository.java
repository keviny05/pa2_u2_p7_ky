package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;

public interface PagoRepository {

    //Create
    public void create(Pago pago);

    //Read por Id
    public Optional<Pago> read(Long id);

    //Read todos
    public List<Pago> readAll();

    //Read por pedidoId (JPQL)
    public Optional<Pago> readByOrder(String pedidoId);

    //Read por campo (Native Query)
    public Optional<Pago> readByOrderNative(String pedidoId);

    //Read todos (Native Query)
    public List<Pago> readAllNative();

    //Read por pedidoId (Named Query)
    public Optional<Pago> readByOrderNamed(String pedidoId);

    //Read por metodo (Named Query)
    public Optional<Pago> readByMethodNamed(Pago.Metodo metodo);

    //Read por campo (Named Native Query)
    public Optional<Pago> readByOrderNamedNative(String pedidoId);

    //Read por campo (Named Native Query)
    public Optional<Pago> readByMethodNamedNative(Pago.Metodo metodo);

    //Update
    public void update(Pago pago);

    //Delete
    public void delete(Long id);

}
