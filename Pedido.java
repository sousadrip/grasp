import java.util.ArrayList;
import java.util.List;

// Pedido.java
public class Pedido {
    private int id;
    private List<ItemDePedido> itens;

    public Pedido(int id) {
        this.id = id;
        this.itens = new ArrayList<>();
    }

    /**
     * =================================================================================================
     * PRINCÍPIO GRASP: CREATOR
     * =================================================================================================
     *
     * Padrao Utilizado: Creator
     *
     * Aplicado em: Classe Pedido, método criarItemDePedido().
     *
     * Justificativa:
     * O princípio Creator sugere que a classe B (ItemDePedido) deve ser criada pela classe A (Pedido) se:
     * 1. A classe A contém ou agrega a classe B. (Pedido contém uma lista de ItemDePedido)
     * 2. A classe A registra a classe B. (Pedido armazena ItemDePedido em sua lista 'itens')
     * 3. A classe A usa intensamente a classe B.
     * 4. A classe A tem os dados de inicialização para a classe B.
     *
     * Neste caso, Pedido contém e registra ItemDePedido. É natural que um Pedido seja responsável
     * por criar e gerenciar seus próprios itens. Isso mantém a coesão e o encapsulamento,
     * pois a responsabilidade de criar o ItemDePedido é colocada na classe que o usa e o armazena.
     *
     * O método criarItemDePedido() encapsula a lógica de criação e adição, garantindo que
     * o ItemDePedido seja corretamente associado ao Pedido.
     */
    public ItemDePedido criarItemDePedido(Produto produto, int quantidade) {
        // A classe Pedido é o Creator, pois ela contém e registra ItemDePedido.
        ItemDePedido item = new ItemDePedido(produto, quantidade);
        this.itens.add(item);
        return item;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemDePedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public int getId() {
        return id;
    }

    public List<ItemDePedido> getItens() {
        return itens;
    }
}
