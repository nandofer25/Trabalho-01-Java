import java.util.Scanner;

public class SistemaAlunos {

    // 1) Método para calcular a média
    public static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    // 2) Método para verificar aprovação
    public static String verificarAprovacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }

    // 3) Método para exibir resultado
    public static void exibirResultado(String nome, double media, String status) {
        System.out.println("\nAluno: " + nome);
        System.out.printf("Média: %.2f\n", media);
        System.out.println("Status: " + status);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 4) Laço FOR para 3 alunos
        for (int i = 1; i <= 3; i++) {

            System.out.print("\nDigite o nome do aluno: ");
            String nome = scanner.nextLine();

            // 5) Entrada das notas
            System.out.print("Nota 1: ");
            double n1 = scanner.nextDouble();

            System.out.print("Nota 2: ");
            double n2 = scanner.nextDouble();

            System.out.print("Nota 3: ");
            double n3 = scanner.nextDouble();
            scanner.nextLine(); // limpar buffer

            // Processamento
            double media = calcularMedia(n1, n2, n3);
            String status = verificarAprovacao(media);

            // Saída
            exibirResultado(nome, media, status);
        }

        scanner.close();
    }
}