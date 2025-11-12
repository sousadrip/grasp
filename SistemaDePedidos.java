import java.util.ArrayList;
import java.util.List;

// SistemaDePedidos.java
public class SistemaDePedidos {
    private List<Pedido> pedidos;
    private int proximoIdPedido = 1;

    public SistemaDePedidos() {
        this.pedidos = new ArrayList<>();
    }

    /**
     * =================================================================================================
     * PRINCÍPIO GRASP: CONTROLLER
     * =================================================================================================
     *
     * Padrao Utilizado: Controller
     *
     * Aplicado em: Classe SistemaDePedidos, métodos criarNovoPedido() e adicionarItemAoPedido().
     *
     * Justificativa:
     * O princípio Controller sugere que a responsabilidade de lidar com eventos do sistema
     * (como a requisição de "criar um novo pedido" ou "adicionar um item") deve ser atribuída
     * a uma classe que represente:
     * 1. O sistema como um todo (fachada do sistema).
     * 2. A raiz de um subsistema.
     * 3. Um objeto que representa o caso de uso ou a sessão.
     *
     * Neste caso, a classe SistemaDePedidos atua como a **fachada do sistema** para todas
     * as operações relacionadas a pedidos. Ela recebe as requisições do usuário (simuladas
     * no método main) e delega a responsabilidade de execução para outras classes.
     *
     * - O método criarNovoPedido() lida com a requisição de iniciar um novo pedido.
     * - O método adicionarItemAoPedido() recebe a requisição de adicionar um item e
     *   delegação a responsabilidade de criação do ItemDePedido para a classe Pedido (Creator).
     *
     * Isso garante que a interface de entrada do sistema seja coesa e que as classes de
     * domínio (como Pedido e ItemDePedido) não sejam sobrecarregadas com a responsabilidade
     * de lidar diretamente com a entrada do sistema.
     */
    public Pedido criarNovoPedido() {
        Pedido novoPedido = new Pedido(proximoIdPedido++);
        pedidos.add(novoPedido);
        System.out.println("-> Novo pedido criado com ID: " + novoPedido.getId());
        return novoPedido;
    }

    public void adicionarItemAoPedido(Pedido pedido, Produto produto, int quantidade) {
        // O Controller delega a responsabilidade de criação do ItemDePedido para o Pedido (Creator).
        pedido.criarItemDePedido(produto, quantidade);
        System.out.println("-> Item adicionado ao Pedido " + pedido.getId() + ": " + quantidade + "x " + produto.getNome());
    }

    public void finalizarPedido(Pedido pedido) {
        System.out.println("\n--- Resumo do Pedido " + pedido.getId() + " ---");
        for (ItemDePedido item : pedido.getItens()) {
            System.out.printf("  %dx %s (R$ %.2f cada) - Subtotal: R$ %.2f\n",
                    item.getQuantidade(),
                    item.getProduto().getNome(),
                    item.getProduto().getPreco(),
                    item.calcularSubtotal());
        }
        System.out.printf("  TOTAL DO PEDIDO: R$ %.2f\n", pedido.calcularTotal());
        System.out.println("--------------------------------\n");
    }
}
