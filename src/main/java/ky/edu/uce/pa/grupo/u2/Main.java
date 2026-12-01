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
        
        Optional<Pedido> pedidoByNumberNamed =
            this.pedidoService.buscarPorNumeroNamed("PED-001");

        if (pedidoByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByNumberNamed.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        Optional<Pedido> pedidoByProductoNamed =
            this.pedidoService.buscarPorProductoNamed("Laptop HP");

        if (pedidoByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByProductoNamed.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        return 0;
    }
}