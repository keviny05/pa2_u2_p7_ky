package ky.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Envio;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    public Optional<Envio> buscarPorId(Long id) {
        return this.envioRepository.read(id);
    }

    public List<Envio> buscarTodos() {
        return this.envioRepository.readAll();
    }

    public Optional<Envio> buscarPorNumeroGuia(String numeroGuia) {
        return this.envioRepository.readByGuideNumber(numeroGuia);
    }

    public Optional<Envio> buscarPorNumeroGuiaNativo(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNative(numeroGuia);
    }

    public List<Envio> buscarTodosNativo() {
        return this.envioRepository.readAllNative();
    }

    public Optional<Envio> buscarPorNumeroGuiaNamed(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNamed(numeroGuia);
    }

    public Optional<Envio> buscarPorRepartidorNamed(String repartidorId) {
        return this.envioRepository.readByDeliveryManNamed(repartidorId);
    }

    public Optional<Envio> buscarPorNumeroGuiaNamedNative(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNamedNative(numeroGuia);
    }

    public Optional<Envio> buscarPorRepartidorNamedNative(String repartidorId) {
        return this.envioRepository.readByDeliveryManNamedNative(repartidorId);
    }

    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    public void eliminar(Long id) {
        this.envioRepository.delete(id);
    }

}
