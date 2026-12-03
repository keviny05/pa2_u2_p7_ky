package ky.edu.uce.pa.grupo.u2;

import ky.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.EnvioService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ky.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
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


        System.out.println("--- BUSCAR TODOS (NATIVE) ---");
        System.out.println("Clientes:  " + clienteService.buscarTodosNativo().size());
        System.out.println("Productos: " + productoService.buscarTodosNativo().size());
        System.out.println("Pedidos:   " + pedidoService.buscarTodosNativo().size());
        System.out.println("Facturas:  " + facturaService.buscarTodosNativo().size());
        System.out.println("Pagos:     " + pagoService.buscarTodosNativo().size());
        System.out.println("Envios:    " + envioService.buscarTodosNativo().size());


        System.out.println("\n--- BUSCAR POR CAMPO (NATIVE) ---");

        clienteService.buscarPorEmailNativo("juan@gmail.com").ifPresentOrElse(
            c -> System.out.println("CLIENTE: " + c.getNombre() + " | " + c.getEmail()),
            () -> System.out.println("CLIENTE no encontrado"));

        productoService.buscarPorNombreNativo("Laptop HP").ifPresentOrElse(
            p -> System.out.println("PRODUCTO: " + p.getNombre() + " | $" + p.getPrecio() + " | stock " + p.getStock()),
            () -> System.out.println("PRODUCTO no encontrado"));

        pedidoService.buscarPorNumeroNativo("PED-001").ifPresentOrElse(
            p -> System.out.println("PEDIDO: " + p.getNumero() + " | " + p.getProducto() + " | $" + p.getPrecio()),
            () -> System.out.println("PEDIDO no encontrado"));

        facturaService.buscarPorNumeroFacturaNativo("FAC-001").ifPresentOrElse(
            f -> System.out.println("FACTURA: " + f.getNumeroFactura() + " | total $" + f.getTotal()),
            () -> System.out.println("FACTURA no encontrada"));

        pagoService.buscarPorPedidoNativo("PED-001").ifPresentOrElse(
            p -> System.out.println("PAGO: " + p.getMetodo() + " | monto $" + p.getMonto()),
            () -> System.out.println("PAGO no encontrado"));

        envioService.buscarPorNumeroGuiaNativo("GUIA-001").ifPresentOrElse(
            e -> System.out.println("ENVIO: " + e.getNumeroGuia() + " | repartidor " + e.getRepartidorId()),
            () -> System.out.println("ENVIO no encontrado"));

        return 0;
    }
}
