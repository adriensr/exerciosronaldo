public class Main {

    public static void main(String[] args) {

        // ==========================================
        // EXERCÍCIO 1 - SalaDeAula
        // ==========================================
        System.out.println("========================================");
        System.out.println("       EXERCÍCIO 1 - SALA DE AULA       ");
        System.out.println("========================================");

        // Construtor sem parâmetros
        SalaDeAula sala1 = new SalaDeAula();
        sala1.imprimirInformacoes();

        // Construtor com parâmetros
        int[][] notas = {
            {8, 7, 9},
            {6, 5, 7},
            {10, 9, 8},
            {4, 6, 5},
            {7, 8, 9}
        };
        SalaDeAula sala2 = new SalaDeAula("Turma A", notas);
        sala2.imprimirInformacoes();

        System.out.println("Todas as notas >= 4? " + sala2.verificarNotasAcima(4));
        System.out.println("Todas as notas >= 7? " + sala2.verificarNotasAcima(7));

        // ==========================================
        // EXERCÍCIO 2 - EstoqueLoja
        // ==========================================
        System.out.println("\n========================================");
        System.out.println("       EXERCÍCIO 2 - ESTOQUE LOJA       ");
        System.out.println("========================================");

        // Construtor sem parâmetros
        EstoqueLoja estoque1 = new EstoqueLoja();
        estoque1.imprimirEstoque();

        // Construtor com parâmetros
        int[][] lotes = {
            {100, 30},
            {200, 150},
            {50,  60},
            {80,  20}
        };
        EstoqueLoja estoque2 = new EstoqueLoja("Notebook", lotes);
        estoque2.imprimirEstoque();

        System.out.println("Algum lote vendeu mais de 100? " + estoque2.verificarLoteCritico(100));
        System.out.println("Algum lote vendeu mais de 50? "  + estoque2.verificarLoteCritico(50));

        // ==========================================
        // EXERCÍCIO 3 - Cinema
        // ==========================================
        System.out.println("\n========================================");
        System.out.println("         EXERCÍCIO 3 - CINEMA           ");
        System.out.println("========================================");

        // Construtor sem parâmetros
        Cinema cinema1 = new Cinema();
        cinema1.imprimirAssentos();

        // Construtor com parâmetros
        boolean[][] assentos = {
            {true,  false, true,  true,  false},
            {false, false, false, false, false},
            {true,  true,  true,  true,  true },
            {true,  false, false, true,  false},
            {false, true,  false, false, true }
        };
        Cinema cinema2 = new Cinema("Cine Star", assentos);
        cinema2.imprimirAssentos();

        System.out.println("Fileira 1 tem mais de 2 ocupados? " + cinema2.verificarLotacaoFileira(1, 2));
        System.out.println("Fileira 3 tem mais de 3 ocupados? " + cinema2.verificarLotacaoFileira(3, 3));
        System.out.println("Fileira 2 tem mais de 1 ocupado?  " + cinema2.verificarLotacaoFileira(2, 1));

        // ==========================================
        // EXERCÍCIO 4 - MatrizNumerica
        // ==========================================
        System.out.println("\n========================================");
        System.out.println("      EXERCÍCIO 4 - MATRIZ NUMÉRICA     ");
        System.out.println("========================================");

        // Construtor sem parâmetros
        MatrizNumerica m1 = new MatrizNumerica();
        m1.imprimirMatriz();

        // Construtor com parâmetros
        int[][] numeros = {
            {5, 2, 1},
            {3, 7, 4},
            {0, 6, 9}
        };
        MatrizNumerica m2 = new MatrizNumerica("Matriz A", numeros);
        m2.imprimirMatriz();

        System.out.println("Diagonal >= 4? " + m2.verificarDiagonal(4));
        System.out.println("Diagonal >= 6? " + m2.verificarDiagonal(6));
    }
}
