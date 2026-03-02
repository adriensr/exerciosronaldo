public class Cinema {

    // Atributos privados
    private String nomeCinema;
    private boolean[][] assentos;

    // Construtor sem parâmetros
    public Cinema() {
        this.nomeCinema = "Cinema Desconhecido";
        this.assentos = new boolean[5][5];
    }

    // Construtor com parâmetros
    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema;
        this.assentos = assentos;
    }

    // Método para imprimir os assentos
    public void imprimirAssentos() {
        System.out.println("Cinema: " + nomeCinema);
        System.out.println("Disposição dos assentos (O = Ocupado, L = Livre):");

        for (int i = 0; i < assentos.length; i++) {
            System.out.print("  Fileira " + (i + 1) + ": ");
            for (int j = 0; j < assentos[i].length; j++) {
                System.out.print(assentos[i][j] ? "[O]" : "[L]");
            }
            System.out.println();
        }
    }

    // Método que verifica se uma fileira ultrapassou o limite de ocupação
    public boolean verificarLotacaoFileira(int numeroFileira, int limiteOcupacao) {
        // Fileira com índice base 1 -> índice do array = numeroFileira - 1
        int indice = numeroFileira - 1;

        if (indice < 0 || indice >= assentos.length) {
            System.out.println("Fileira inválida: " + numeroFileira);
            return false;
        }

        int ocupados = 0;
        for (boolean assento : assentos[indice]) {
            if (assento) {
                ocupados++;
            }
        }

        return ocupados > limiteOcupacao;
    }

    // Método main para testar
    public static void main(String[] args) {

        // Teste com construtor sem parâmetros
        System.out.println("=== Construtor sem parâmetros ===");
        Cinema cinema1 = new Cinema();
        cinema1.imprimirAssentos();

        // Teste com construtor com parâmetros
        System.out.println("\n=== Construtor com parâmetros ===");
        boolean[][] assentos = {
            {true,  false, true,  true,  false},
            {false, false, false, false, false},
            {true,  true,  true,  true,  true },
            {true,  false, false, true,  false},
            {false, true,  false, false, true }
        };
        Cinema cinema2 = new Cinema("Cine Star", assentos);
        cinema2.imprimirAssentos();

        // Teste do método verificarLotacaoFileira
        System.out.println("\n=== Verificação de Lotação ===");
        System.out.println("Fileira 1 tem mais de 2 ocupados? " + cinema2.verificarLotacaoFileira(1, 2));
        System.out.println("Fileira 3 tem mais de 3 ocupados? " + cinema2.verificarLotacaoFileira(3, 3));
        System.out.println("Fileira 2 tem mais de 1 ocupado?  " + cinema2.verificarLotacaoFileira(2, 1));
    }
}
