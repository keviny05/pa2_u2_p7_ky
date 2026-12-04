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

    //Read por campo (Native Query)
    public Optional<Cliente> readByEmailNative(String email);

    //Read todos (Native Query)
    public List<Cliente> readAllNative();

    //Read por email (Named Query)
    public Optional<Cliente> readByEmailNamed(String email);

    //Read por nombre (Named Query)
    public Optional<Cliente> readByNameNamed(String nombre);

    //Read por campo (Named Native Query)
    public Optional<Cliente> readByEmailNamedNative(String email);

    //Read por campo (Named Native Query)
    public Optional<Cliente> readByNameNamedNative(String nombre);

    //Update
    public void update(Cliente cliente);

    //Delete
    public void delete(Long id);

}
