// ItemDePedido.java
public class ItemDePedido {
    private Produto produto;
    private int quantidade;

    // O construtor é package-private ou default para reforçar que
    // a criação deve ser feita pela classe Pedido (Creator).
    ItemDePedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
