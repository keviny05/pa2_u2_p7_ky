package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Auditoria;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;



@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }
}