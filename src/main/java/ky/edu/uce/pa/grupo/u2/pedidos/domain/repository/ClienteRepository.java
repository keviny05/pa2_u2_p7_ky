package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    //Create
    public void create(Cliente cliente);

    //Read por Id
    public Optional<Cliente> read(Long id);

    //Read todos
    public List<Cliente> readAll();

    //Read por email (JPQL)
    public Optional<Cliente> readByEmail(String email);

    //Update
    public void update(Cliente cliente);

    //Delete
    public void delete(Long id);

}
