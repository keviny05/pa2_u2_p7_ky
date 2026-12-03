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
 List<Pedido> lista1 = this.pedidoService.buscarTodosCriteria("PED-001", null, null);
        lista1.forEach(System.out::println);
 
        List<Pedido> lista2 = this.pedidoService.buscarTodosCriteria(null, "laptop", null);
        lista2.forEach(System.out::println);
 
        List<Pedido> lista3 = this.pedidoService.buscarTodosCriteria(null, null, 100.0);
        lista3.forEach(System.out::println);
 
        List<Pedido> lista4 = this.pedidoService.buscarTodosCriteria("PED-001", "laptop", 100.0);
        lista4.forEach(System.out::println);
        return 0;
    }
}