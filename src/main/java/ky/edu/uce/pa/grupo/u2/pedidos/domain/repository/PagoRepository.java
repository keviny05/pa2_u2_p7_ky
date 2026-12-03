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

    //Update
    public void update(Pago pago);

    //Delete
    public void delete(Long id);

}
