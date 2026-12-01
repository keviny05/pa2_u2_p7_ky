package ky.edu.uce.pa.grupo.u2;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ky.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        Optional<Pedido> pedidoByNumberNamedNative =
            this.pedidoService.buscarPorNumeroNamedNative("PED-001");

        if (pedidoByNumberNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByNumberNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        Optional<Pedido> pedidoByProductoNamedNative =
            this.pedidoService.buscarPorProductoNamedNative("Laptop HP");

        if (pedidoByProductoNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por producto: " + pedidoByProductoNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }
        
        

        return 0;
    }
}