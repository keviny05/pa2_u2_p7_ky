package ky.edu.uce.pa.grupo.u2.pedidos.infrestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(String id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
            "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
            Pedido.class
        );

        query.setParameter("numeroVariable", numero);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }

        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
            "SELECT p FROM Pedido p",
            Pedido.class
        );
        
        return query.getResultList();
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(String id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
        "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
        Pedido.class
        );

        query.setParameter("numero", numero);

        List<Pedido> resultados = query.getResultList();

        if (resultados.isEmpty()) {
        return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Pedido> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM pedidos p",
            Pedido.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorNumero",Pedido.class );
        query.setParameter("numero", numero);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return Optional.ofNullable(pedido);    
    }


    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProducto",Pedido.class );
        query.setParameter("producto", producto);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return Optional.ofNullable(pedido);    
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative",Pedido.class );
        query.setParameter("numero", numero);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return Optional.ofNullable(pedido); 
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",Pedido.class );
        query.setParameter("producto", producto);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return Optional.ofNullable(pedido); 
    }

    @Override
    public Optional<Pedido> ReadByNumberCriteria(String numeroParametro) {
        // 1. Creamos la clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definimos que me va a responder la consulta
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);


        // 3. Definimos la tabla de la que vamos a consultar
        Root<Pedido> entidad =myQuery.from(Pedido.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condicion es un predicado  y se pueden concatenar con and() o or()
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numeroParametro);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        // 6. Ejecutamos la consulta
        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);

        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return Optional.ofNullable(pedido);
        
    }

    @Override
    public List<Pedido> ReadAllFilter(String numero, String producto, Double precioMinimo) {

        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);

        Root<Pedido> entidad =myQuery.from(Pedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (numero != null && !numero.isEmpty()) {
            Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condicionNumero);
        }

        if (producto != null && !producto.isEmpty()) {
            Predicate condicionProducto = myBuilder.like(entidad.get("producto"), "%" + producto + "%");
            condiciones.add(condicionProducto);
        }

        if (precioMinimo != null) {
            Predicate condicionPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
            condiciones.add(condicionPrecio);
        }

        myQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);   
        }
    
        return query.getResultList();
    }

}