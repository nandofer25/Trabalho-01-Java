import java.util.Scanner;

public class LerCincoNotas 
    public static void main(String[] args) {
        Scanner  = new Scanner(System.in);
        double [] notas = new double[5]; // Cria um vetor para 5 notas 
        double soma = 0;
        
         // Estrutura de repetição para ler as 5 notas
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            soma += notas[i]; // Soma as notas

        // Exibe as notas digitadas
        System.out.println("\nNotas digitadas:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        // Calcula e exibe a média
        double media = soma / 5;
        System.out.println("A média é: " + media);

        scanner.close();
    }
}

    