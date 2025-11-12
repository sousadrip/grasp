// Principal.java
public class Principal {
    public static void main(String[] args) {
        // 1. Configuração inicial (Classes de Suporte)
        Produto livro = new Produto("Livro 'GRASP Essencial'", 50.00);
        Produto caneta = new Produto("Caneta Esferográfica", 5.00);

        // 2. Aplicação do Princípio GRASP: Controller
        // A classe SistemaDePedidos atua como o Controller, recebendo e coordenando
        // as requisições do sistema.
        SistemaDePedidos sistema = new SistemaDePedidos();

        // Operação 1: Criar um novo pedido
        Pedido pedido1 = sistema.criarNovoPedido();

        // Operação 2: Adicionar itens ao pedido
        // O Controller (SistemaDePedidos) recebe a requisição e delega a criação
        // do ItemDePedido para o Pedido (Creator).
        sistema.adicionarItemAoPedido(pedido1, livro, 2);
        sistema.adicionarItemAoPedido(pedido1, caneta, 10);

        // Operação 3: Finalizar e exibir o resumo
        sistema.finalizarPedido(pedido1);

        // Exemplo de um segundo pedido
        Pedido pedido2 = sistema.criarNovoPedido();
        sistema.adicionarItemAoPedido(pedido2, livro, 1);
        sistema.finalizarPedido(pedido2);
    }
}
