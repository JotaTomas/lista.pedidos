import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.NoSuchElementException;
import java.util.Random;

public class ListaPedidos {
    private static class Node {
        Pedido pedido;
        Node next;
        Node(Pedido p) { this.pedido = p; }
    }

    private Node head;
    private Node tail;
    private int size;

    public int tamanho() { return size; }
    public boolean estaVazia() { return size == 0; }
    public Pedido obterCabeca() { return head == null ? null : head.pedido.copy(); }
    public Pedido obterCauda() { return tail == null ? null : tail.pedido.copy(); }

    public Pedido buscarPorId(String id) {
        Node cur = head;
        while (cur != null) {
            if (cur.pedido.id.equals(id)) return cur.pedido.copy();
            cur = cur.next;
        }
        return null;
    }

    public Pedido buscarPorPosicao(int pos) {
        if (pos < 0 || pos >= size) return null;
        Node cur = head;
        for (int i = 0; i < pos; i++) cur = cur.next;
        return cur.pedido.copy();
    }

    public boolean inserirPedido(Pedido p, boolean replaceIfDuplicate) {
        if (p == null) throw new IllegalArgumentException("Pedido nulo");
        Node existente = findNodeById(p.id);
        if (existente != null) {
            if (!replaceIfDuplicate) return false;
            existente.pedido = p.copy();
            aplicarAcrescimos(existente.pedido);
            return true;
        }
        Pedido novo = p.copy();
        aplicarAcrescimos(novo);
        switch (p.tipo) {
            case URGENTE:
                inserirInicioNode(new Node(novo));
                break;
            case PRIORITARIO:
                int posMedia = size / 2;
                inserirNaPosicaoNode(new Node(novo), posMedia);
                break;
            case NORMAL:
            default:
                inserirFimNode(new Node(novo));
                break;
        }
        return true;
    }

    private void aplicarAcrescimos(Pedido p) {
        BigDecimal fator = BigDecimal.ONE;
        if (p.tipo == Pedido.Tipo.URGENTE) fator = BigDecimal.valueOf(1.20);
        else if (p.tipo == Pedido.Tipo.PRIORITARIO) fator = BigDecimal.valueOf(1.10);
        p.valor = p.valor.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }

    private void inserirInicioNode(Node node) {
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head = node;
        }
        size++;
    }

    private void inserirFimNode(Node node) {
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    private void inserirNaPosicaoNode(Node node, int pos) {
        if (pos <= 0) { inserirInicioNode(node); return; }
        if (pos >= size) { inserirFimNode(node); return; }
        Node cur = head;
        for (int i = 0; i < pos - 1; i++) cur = cur.next;
        node.next = cur.next;
        cur.next = node;
        size++;
    }

    public Pedido removerInicio() {
        if (estaVazia()) throw new NoSuchElementException("Lista vazia");
        Node rem = head;
        head = head.next;
        if (head == null) tail = null;
        rem.next = null;
        size--;
        return rem.pedido.copy();
    }

    public Pedido removerFim() {
        if (estaVazia()) throw new NoSuchElementException("Lista vazia");
        if (head == tail) {
            Pedido p = head.pedido.copy();
            head = tail = null;
            size = 0;
            return p;
        }
        Node cur = head;
        while (cur.next != tail) cur = cur.next;
        Pedido p = tail.pedido.copy();
        cur.next = null;
        tail = cur;
        size--;
        return p;
    }

    public Pedido removerPosicao(int k) {
        if (k < 0 || k >= size) return null;
        if (k == 0) return removerInicio();
        if (k == size - 1) return removerFim();
        Node cur = head;
        for (int i = 0; i < k - 1; i++) cur = cur.next;
        Node rem = cur.next;
        cur.next = rem.next;
        rem.next = null;
        size--;
        return rem.pedido.copy();
    }

    public boolean removerPorId(String id) {
        if (estaVazia()) return false;
        if (head.pedido.id.equals(id)) {
            removerInicio();
            return true;
        }
        Node cur = head;
        while (cur.next != null && !cur.next.pedido.id.equals(id)) cur = cur.next;
        if (cur.next == null) return false;
        Node rem = cur.next;
        cur.next = rem.next;
        if (rem == tail) tail = cur;
        rem.next = null;
        size--;
        return true;
    }

    public Pedido removerAleatorio() {
        if (estaVazia()) return null;
        Random rnd = new Random();
        int k = rnd.nextInt(size);
        return removerPosicao(k);
    }

    public void imprimirLista() {
        System.out.println("Lista (tamanho=" + size + "):");
        Node cur = head;
        int i = 0;
        while (cur != null) {
            System.out.println(" [" + i + "] " + cur.pedido);
            cur = cur.next;
            i++;
        }
    }

    private Node findNodeById(String id) {
        Node cur = head;
        while (cur != null) {
            if (cur.pedido.id.equals(id)) return cur;
            cur = cur.next;
        }
        return null;
    }
}