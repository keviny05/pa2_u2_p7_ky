package ky.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ky.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ky.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Optional<Pedido> pedido = this.pedidoService.buscarPorNumeroNativo("3");
        pedido.ifPresent(System.out::println);

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorNumeroNamed("3");
        pedido2.ifPresent(System.out::println);

        List<Pedido> pedido3 = this.pedidoService.buscarTodos();
        pedido3.forEach(System.out::println);

        return 0;
    }
}