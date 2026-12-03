package ky.edu.uce.pa.grupo.u2;


import java.time.LocalDateTime;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ky.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.EnvioService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Envio;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    @Inject
    private ProductoService productoService;

    @Inject
    private PedidoService pedidoService;

    @Inject
    private FacturaService facturaService;

    @Inject
    private PagoService pagoService;

    @Inject
    private EnvioService envioService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan@gmail.com");
        cliente.setTelefono("0991234567");
        cliente.setDireccion("Quito - Ecuador");

        clienteService.guardar(cliente);

        System.out.println("CLIENTE CREADO");

        Producto producto = new Producto();
        producto.setNombre("Laptop HP");
        producto.setPrecio(850.00);
        producto.setStock(10);

        productoService.guardar(producto);

        System.out.println("PRODUCTO CREADO");

        Pedido pedido = new Pedido();
        pedido.setProducto("Laptop HP");
        pedido.setPrecio(850.00);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("PED-001");

        pedidoService.guardar(pedido);

        System.out.println("PEDIDO CREADO");

        Factura factura = new Factura();
        factura.setPedidoId("PED-001");
        factura.setNumeroFactura("FAC-001");
        factura.setFechaEmision(LocalDateTime.now());
        factura.setTotal(850.00);

        facturaService.guardar(factura);

        System.out.println("FACTURA CREADA");

        Pago pago = new Pago();
        pago.setPedidoId("PED-001");
        pago.setMetodo(Pago.Metodo.TARJETA);
        pago.setMonto(850.00);

        pagoService.guardar(pago);

        System.out.println("PAGO CREADO");
        
        Envio envio = new Envio();
        envio.setPedidoId("PED-001");
        envio.setRepartidorId("REP-001");
        envio.setNumeroGuia("GUIA-001");

        envioService.guardar(envio);

        System.out.println("ENVIO CREADO");

        System.out.println("TODAS LAS ENTIDADES FUERON CREADAS");

        return 0;
    }
}