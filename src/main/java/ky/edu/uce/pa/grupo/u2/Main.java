package ky.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;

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
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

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

        System.out.println("\n--- BUSCAR TODOS (JPQL) ---");
        System.out.println("Clientes:  " + clienteService.buscarTodos().size());
        System.out.println("Productos: " + productoService.buscarTodos().size());
        System.out.println("Pedidos:   " + pedidoService.buscarTodos().size());
        System.out.println("Facturas:  " + facturaService.buscarTodos().size());
        System.out.println("Pagos:     " + pagoService.buscarTodos().size());
        System.out.println("Envios:    " + envioService.buscarTodos().size());

        System.out.println("\n--- BUSCAR POR CAMPO (JPQL) ---");

        clienteService.buscarPorEmail("juan@gmail.com").ifPresentOrElse(
            c -> System.out.println("CLIENTE: " + c.getNombre() + " | " + c.getEmail()),
            () -> System.out.println("CLIENTE no encontrado"));

        productoService.buscarPorNombre("Laptop HP").ifPresentOrElse(
            p -> System.out.println("PRODUCTO: " + p.getNombre() + " | $" + p.getPrecio() + " | stock " + p.getStock()),
            () -> System.out.println("PRODUCTO no encontrado"));

        pedidoService.buscarPorNumero("PED-001").ifPresentOrElse(
            p -> System.out.println("PEDIDO: " + p.getNumero() + " | " + p.getProducto() + " | $" + p.getPrecio()),
            () -> System.out.println("PEDIDO no encontrado"));

        facturaService.buscarPorNumeroFactura("FAC-001").ifPresentOrElse(
            f -> System.out.println("FACTURA: " + f.getNumeroFactura() + " | total $" + f.getTotal()),
            () -> System.out.println("FACTURA no encontrada"));

        pagoService.buscarPorPedido("PED-001").ifPresentOrElse(
            p -> System.out.println("PAGO: " + p.getMetodo() + " | monto $" + p.getMonto()),
            () -> System.out.println("PAGO no encontrado"));

        envioService.buscarPorNumeroGuia("GUIA-001").ifPresentOrElse(
            e -> System.out.println("ENVIO: " + e.getNumeroGuia() + " | repartidor " + e.getRepartidorId()),
            () -> System.out.println("ENVIO no encontrado"));

        return 0;
    }
}
