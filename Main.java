public class Main {
    public static void main(String[] args) {

        Transportadora empresa = new Transportadora();

        Encomenda pacote = new Encomenda("a", "eu", "embalando", 1);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("b", "eu", "embalando", 2);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("c", "eu", "embalando", 3);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("d", "eu", "embalando", 4);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("e", "eu", "embalando", 5);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("f", "eu", "embalando", 6);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("g", "eu", "embalando", 7);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("h", "eu", "embalando", 8);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("i", "eu", "embalando", 9);
        empresa.adicionarEncomenda(pacote);
        pacote = new Encomenda("j", "eu", "embalando", 10);
        empresa.adicionarEncomenda(pacote);

        empresa.listarEncomendas();

        System.out.println("\n" + empresa.buscarPorCodigo(1) + "\n");

        empresa.atualizarStatus("entregue");

        empresa.listarEncomendas();

    }
}