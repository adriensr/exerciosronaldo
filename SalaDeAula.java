public class SalaDeAula {

    // Atributos privados
    private String nomeTurma;
    private int[][] notasAlunos;

    // Construtor sem parâmetros
    public SalaDeAula() {
        this.nomeTurma = "Turma Desconhecida";
        this.notasAlunos = new int[5][3];
    }

    // Construtor com parâmetros
    public SalaDeAula(String nomeTurma, int[][] notasAlunos) {
        this.nomeTurma = nomeTurma;
        this.notasAlunos = notasAlunos;
    }

    // Método para imprimir informações da turma
    public void imprimirInformacoes() {
        System.out.println("Turma: " + nomeTurma);
        System.out.println("Notas dos alunos:");

        for (int i = 0; i < notasAlunos.length; i++) {
            System.out.print("  Aluno " + (i + 1) + ": ");
            for (int j = 0; j < notasAlunos[i].length; j++) {
                System.out.print(notasAlunos[i][j]);
                if (j < notasAlunos[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    // Método que verifica se todas as notas são >= ao valor mínimo
    public boolean verificarNotasAcima(int valorMinimo) {
        for (int[] notasAluno : notasAlunos) {
            for (int nota : notasAluno) {
                if (nota < valorMinimo) {
                    return false;
                }
            }
        }
        return true;
    }

    // Método main para testar a classe
    public static void main(String[] args) {

        // Teste com construtor sem parâmetros
        System.out.println("=== Construtor sem parâmetros ===");
        SalaDeAula sala1 = new SalaDeAula();
        sala1.imprimirInformacoes();

        // Teste com construtor com parâmetros
        System.out.println("\n=== Construtor com parâmetros ===");
        int[][] notas = {
            {8, 7, 9},
            {6, 5, 7},
            {10, 9, 8},
            {4, 6, 5},
            {7, 8, 9}
        };
        SalaDeAula sala2 = new SalaDeAula("Turma A", notas);
        sala2.imprimirInformacoes();

        // Teste do método verificarNotasAcima
        System.out.println("\n=== Verificação de Notas ===");
        System.out.println("Todas as notas >= 4? " + sala2.verificarNotasAcima(4));
        System.out.println("Todas as notas >= 7? " + sala2.verificarNotasAcima(7));
    }
}
