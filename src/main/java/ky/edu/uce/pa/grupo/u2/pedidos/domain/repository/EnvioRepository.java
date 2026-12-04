package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Envio;

public interface EnvioRepository {

    //Create
    public void create(Envio envio);

    //Read por Id
    public Optional<Envio> read(Long id);

    //Read todos
    public List<Envio> readAll();

    //Read por numeroGuia (JPQL)
    public Optional<Envio> readByGuideNumber(String numeroGuia);

    //Read por campo (Native Query)
    public Optional<Envio> readByGuideNumberNative(String numeroGuia);

    //Read todos (Native Query)
    public List<Envio> readAllNative();

    //Read por numeroGuia (Named Query)
    public Optional<Envio> readByGuideNumberNamed(String numeroGuia);

    //Read por repartidorId (Named Query)
    public Optional<Envio> readByDeliveryManNamed(String repartidorId);

    //Read por campo (Named Native Query)
    public Optional<Envio> readByGuideNumberNamedNative(String numeroGuia);

    //Read por campo (Named Native Query)
    public Optional<Envio> readByDeliveryManNamedNative(String repartidorId);

    //Update
    public void update(Envio envio);

    //Delete
    public void delete(Long id);

}
