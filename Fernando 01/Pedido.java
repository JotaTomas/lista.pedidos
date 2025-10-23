import java.math.BigDecimal;

public class Pedido {
    public String id;
    public String nomeCliente;
    public String item;
    public int quantidade;
    public BigDecimal valor;
    public Tipo tipo;

    public enum Tipo { URGENTE, PRIORITARIO, NORMAL }

    public Pedido(String id, String nomeCliente, String item, int quantidade, BigDecimal valor, Tipo tipo) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor = valor.setScale(2, java.math.RoundingMode.HALF_UP);
        this.tipo = tipo;
    }

    public Pedido copy() {
        return new Pedido(id, nomeCliente, item, quantidade, valor, tipo);
    }

    @Override
    public String toString() {
        return String.format("Pedido{id='%s', cliente='%s', item='%s', q=%d, valor=%s, tipo=%s}",
                id, nomeCliente, item, quantidade, valor.toString(), tipo);
    }
}