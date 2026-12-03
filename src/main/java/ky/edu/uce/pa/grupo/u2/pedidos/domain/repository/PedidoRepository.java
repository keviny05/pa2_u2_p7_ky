package ky.edu.uce.pa.grupo.u2.pedidos.domain.repository;


import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void create(Pedido pedido);

    public Optional<Pedido> read(String id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();
    
    public Optional<Pedido> readByNumberNative(String numero);

    public List<Pedido> readAllNative();

    public Optional<Pedido> readByNumberNamed(String numero);
    
    public Optional<Pedido> readByProductNamed(String producto);

    public Optional<Pedido> readByNumberNamedNative(String numero);
    
    public Optional<Pedido> readByProductNamedNative(String producto);

    public Optional<Pedido> ReadByNumberCriteria(String numero);

    
    public List<Pedido> ReadAllFilter(String numero, String producto, Double precioMinimo);

    public void update(Pedido pedido);

    public void delete(String id);
}