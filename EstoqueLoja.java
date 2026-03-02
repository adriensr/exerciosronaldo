public class EstoqueLoja {

    // Atributos privados
    private String nomeProduto;
    private int[][] quantidadesPorLote;

    // Construtor sem parâmetros
    public EstoqueLoja() {
        this.nomeProduto = "Produto Desconhecido";
        this.quantidadesPorLote = new int[4][2];
    }

    // Construtor com parâmetros
    public EstoqueLoja(String nomeProduto, int[][] quantidadesPorLote) {
        this.nomeProduto = nomeProduto;
        this.quantidadesPorLote = quantidadesPorLote;
    }

    // Método para imprimir o estoque
    public void imprimirEstoque() {
        System.out.println("Produto: " + nomeProduto);
        System.out.println("Estoque por lote:");

        for (int i = 0; i < quantidadesPorLote.length; i++) {
            System.out.println("  Lote " + (i + 1) +
                " | Disponível: " + quantidadesPorLote[i][0] +
                " | Vendido: "    + quantidadesPorLote[i][1]);
        }
    }

    // Método que verifica se algum lote ultrapassou o limite de vendas
    public boolean verificarLoteCritico(int limiteVenda) {
        for (int[] lote : quantidadesPorLote) {
            if (lote[1] > limiteVenda) {
                return true;
            }
        }
        return false;
    }

    // Método main para testar
    public static void main(String[] args) {

        // Teste com construtor sem parâmetros
        System.out.println("=== Construtor sem parâmetros ===");
        EstoqueLoja estoque1 = new EstoqueLoja();
        estoque1.imprimirEstoque();

        // Teste com construtor com parâmetros
        System.out.println("\n=== Construtor com parâmetros ===");
        int[][] lotes = {
            {100, 30},
            {200, 150},
            {50,  60},
            {80,  20}
        };
        EstoqueLoja estoque2 = new EstoqueLoja("Notebook", lotes);
        estoque2.imprimirEstoque();

        // Teste do método verificarLoteCritico
        System.out.println("\n=== Verificação de Lote Crítico ===");
        System.out.println("Algum lote vendeu mais de 100? " + estoque2.verificarLoteCritico(100));
        System.out.println("Algum lote vendeu mais de 50? "  + estoque2.verificarLoteCritico(50));
    }
}
