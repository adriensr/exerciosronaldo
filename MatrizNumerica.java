public class MatrizNumerica {

    // Atributos privados
    private String nomeMatriz;
    private int[][] matrizNumeros;

    // Construtor sem parâmetros
    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[3][3]; // inicializada com zeros por padrão
    }

    // Construtor com parâmetros
    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    // Método para imprimir a matriz
    public void imprimirMatriz() {
        System.out.println("Matriz: " + nomeMatriz);
        for (int i = 0; i < matrizNumeros.length; i++) {
            System.out.print("  [ ");
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                System.out.printf("%4d", matrizNumeros[i][j]);
            }
            System.out.println("  ]");
        }
    }

    // Método que verifica se todos os valores da diagonal principal são >= valorMinimo
    public boolean verificarDiagonal(int valorMinimo) {
        int tamanho = Math.min(matrizNumeros.length, matrizNumeros[0].length);

        for (int i = 0; i < tamanho; i++) {
            if (matrizNumeros[i][i] < valorMinimo) {
                return false;
            }
        }
        return true;
    }

    // Método main para testar
    public static void main(String[] args) {

        // Teste com construtor sem parâmetros
        System.out.println("=== Construtor sem parâmetros ===");
        MatrizNumerica m1 = new MatrizNumerica();
        m1.imprimirMatriz();

        // Teste com construtor com parâmetros
        System.out.println("\n=== Construtor com parâmetros ===");
        int[][] numeros = {
            {5, 2, 1},
            {3, 7, 4},
            {0, 6, 9}
        };
        MatrizNumerica m2 = new MatrizNumerica("Matriz A", numeros);
        m2.imprimirMatriz();

        // Diagonal principal: 5, 7, 9
        System.out.println("\n=== Verificação da Diagonal Principal ===");
        System.out.println("Diagonal >= 4? " + m2.verificarDiagonal(4)); // 5,7,9 >= 4 -> true
        System.out.println("Diagonal >= 6? " + m2.verificarDiagonal(6)); // 5 < 6      -> false
    }
}
