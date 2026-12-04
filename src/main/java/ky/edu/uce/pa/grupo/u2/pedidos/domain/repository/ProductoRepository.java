package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    //Create
    public void create(Producto producto);

    //Read por Id
    public Optional<Producto> read(Long id);

    //Read todos
    public List<Producto> readAll();

    //Read por nombre (JPQL)
    public Optional<Producto> readByName(String nombre);

    //Read por campo (Native Query)
    public Optional<Producto> readByNameNative(String nombre);

    //Read todos (Native Query)
    public List<Producto> readAllNative();

    //Read por nombre (Named Query)
    public Optional<Producto> readByNameNamed(String nombre);

    //Read por precio (Named Query)
    public Optional<Producto> readByPriceNamed(Double precio);

    //Read por campo (Named Native Query)
    public Optional<Producto> readByNameNamedNative(String nombre);

    //Read por campo (Named Native Query)
    public Optional<Producto> readByPriceNamedNative(Double precio);

    //Update
    public void update(Producto producto);

    //Delete
    public void delete(Long id);

}
