package ky.edu.uce.pa.grupo.u2;

import ky.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.EnvioService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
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

        System.out.println("--- NAMED NATIVE QUERY ---");

        clienteService.buscarPorEmailNamedNative("juan@gmail.com").ifPresentOrElse(
            c -> System.out.println("CLIENTE por email: " + c.getNombre() + " | " + c.getEmail()),
            () -> System.out.println("CLIENTE por email no encontrado"));

        clienteService.buscarPorNombreNamedNative("Juan Perez").ifPresentOrElse(
            c -> System.out.println("CLIENTE por nombre: " + c.getNombre() + " | " + c.getEmail()),
            () -> System.out.println("CLIENTE por nombre no encontrado"));

        productoService.buscarPorNombreNamedNative("Laptop HP").ifPresentOrElse(
            p -> System.out.println("PRODUCTO por nombre: " + p.getNombre() + " | $" + p.getPrecio() + " | stock " + p.getStock()),
            () -> System.out.println("PRODUCTO por nombre no encontrado"));

        productoService.buscarPorPrecioNamedNative(850.00).ifPresentOrElse(
            p -> System.out.println("PRODUCTO por precio: " + p.getNombre() + " | $" + p.getPrecio()),
            () -> System.out.println("PRODUCTO por precio no encontrado"));

        pedidoService.buscarPorNumeroNamedNative("PED-001").ifPresentOrElse(
            p -> System.out.println("PEDIDO por numero: " + p.getNumero() + " | " + p.getProducto() + " | $" + p.getPrecio()),
            () -> System.out.println("PEDIDO por numero no encontrado"));

        pedidoService.buscarPorProductoNamedNative("Laptop HP").ifPresentOrElse(
            p -> System.out.println("PEDIDO por producto: " + p.getNumero() + " | " + p.getProducto()),
            () -> System.out.println("PEDIDO por producto no encontrado"));

        facturaService.buscarPorNumeroFacturaNamedNative("FAC-001").ifPresentOrElse(
            f -> System.out.println("FACTURA por numero: " + f.getNumeroFactura() + " | total $" + f.getTotal()),
            () -> System.out.println("FACTURA por numero no encontrada"));

        facturaService.buscarPorPedidoNamedNative("PED-001").ifPresentOrElse(
            f -> System.out.println("FACTURA por pedido: " + f.getNumeroFactura() + " | pedido " + f.getPedidoId()),
            () -> System.out.println("FACTURA por pedido no encontrada"));

        pagoService.buscarPorPedidoNamedNative("PED-001").ifPresentOrElse(
            p -> System.out.println("PAGO por pedido: " + p.getMetodo() + " | monto $" + p.getMonto()),
            () -> System.out.println("PAGO por pedido no encontrado"));

        pagoService.buscarPorMetodoNamedNative(Pago.Metodo.TARJETA).ifPresentOrElse(
            p -> System.out.println("PAGO por metodo: " + p.getMetodo() + " | pedido " + p.getPedidoId()),
            () -> System.out.println("PAGO por metodo no encontrado"));

        envioService.buscarPorNumeroGuiaNamedNative("GUIA-001").ifPresentOrElse(
            e -> System.out.println("ENVIO por guia: " + e.getNumeroGuia() + " | repartidor " + e.getRepartidorId()),
            () -> System.out.println("ENVIO por guia no encontrado"));

        envioService.buscarPorRepartidorNamedNative("REP-001").ifPresentOrElse(
            e -> System.out.println("ENVIO por repartidor: " + e.getNumeroGuia() + " | repartidor " + e.getRepartidorId()),
            () -> System.out.println("ENVIO por repartidor no encontrado"));

        return 0;
    }
}
