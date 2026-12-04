package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return this.clienteRepository.read(id);
    }

    public List<Cliente> buscarTodos() {
        return this.clienteRepository.readAll();
    }

    public Optional<Cliente> buscarPorEmail(String email) {
        return this.clienteRepository.readByEmail(email);
    }

    public Optional<Cliente> buscarPorEmailNativo(String email) {
        return this.clienteRepository.readByEmailNative(email);
    }

    public List<Cliente> buscarTodosNativo() {
        return this.clienteRepository.readAllNative();
    }

    public Optional<Cliente> buscarPorEmailNamed(String email) {
        return this.clienteRepository.readByEmailNamed(email);
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.clienteRepository.readByNameNamed(nombre);
    }

    public Optional<Cliente> buscarPorEmailNamedNative(String email) {
        return this.clienteRepository.readByEmailNamedNative(email);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.clienteRepository.readByNameNamedNative(nombre);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Long id) {
        this.clienteRepository.delete(id);
    }

}
