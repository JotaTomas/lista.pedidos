import java.math.BigDecimal;

public class TestListaPedidos {
    public static void main(String[] args) {
        ListaPedidos lista = new ListaPedidos();

        Pedido p1 = new Pedido("001", "Ana", "Coxinha", 2, new BigDecimal("8.00"), Pedido.Tipo.NORMAL);
        Pedido p2 = new Pedido("002", "Bruno", "Hamburguer", 1, new BigDecimal("15.00"), Pedido.Tipo.URGENTE);
        Pedido p3 = new Pedido("003", "Carla", "Refrigerante", 3, new BigDecimal("6.00"), Pedido.Tipo.PRIORITARIO);
        Pedido p4 = new Pedido("004", "Diego", "Pizza", 1, new BigDecimal("25.50"), Pedido.Tipo.NORMAL);

        lista.inserirPedido(p1, false);
        lista.inserirPedido(p2, false);
        lista.inserirPedido(p3, false);
        lista.inserirPedido(p4, false);

        lista.imprimirLista();

        System.out.println("\nRemover início: " + lista.removerInicio());
        System.out.println("Remover fim: " + lista.removerFim());
        lista.imprimirLista();

        System.out.println("\nInserir duplicado (003) sem replace:");
        Pedido p3dup = new Pedido("003", "Carla2", "Suco", 1, new BigDecimal("5.00"), Pedido.Tipo.NORMAL);
        boolean ok = lista.inserirPedido(p3dup, false);
        System.out.println("Resultado: " + ok);

        System.out.println("\nInserir duplicado (003) com replace:");
        boolean ok2 = lista.inserirPedido(p3dup, true);
        System.out.println("Resultado: " + ok2);
        lista.imprimirLista();

        System.out.println("\nRemoção aleatória: " + lista.removerAleatorio());
        lista.imprimirLista();
    }
}