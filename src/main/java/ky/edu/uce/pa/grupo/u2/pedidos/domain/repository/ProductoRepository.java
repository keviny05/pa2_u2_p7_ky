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

    //Update
    public void update(Producto producto);

    //Delete
    public void delete(Long id);

}
