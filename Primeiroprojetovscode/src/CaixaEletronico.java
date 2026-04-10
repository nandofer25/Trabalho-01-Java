import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double saldo = 0; // Saldo inicial
        double LimiteSaqueDiario = 500;
        double totalSaqueDiario = 0;
        String senhaCorreta = "1234"; // Senha padrão
        int tentativas = 0;
        boolean acessoAutorizado = false

        // Solicitar senha
        while (tentativas < 3 ) {
            System.out.print("Digite a senha (4 digitos): ");
            String senha = scanner.nextLine();
            If (senha.equals(senhaCorreta)){
                acessoAutorizado = true;
                break
            } else {
                System.out.println("Senha incorreta. Tente novamente.");
                tentativas++;
            }
        }
        if(!acessoAutorizado){
            System.out.print("Número máximo de tentativas atingido. Saindo...");
            return; // Encerra programa
            }
            int opcao;    
            do  {
            //Exibir menu
            System.out.println("Caixa Eletrônico ");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depósitar dinheiro");
            System.out.println("3. Sacar dinheiro");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
        
        }
        switch (opcao) {
            case 1:
                // Consultar saldo
                System.out.printf("Seu saldo é: R$ %.2f%n", saldo);
                break;

                case 2:
                // Depositar dinheiro
                System.out.printf("Dgite o valor a depositar: R$ ");
                Double ValorDeposito = scanner.nextDouble();
                If (ValorDeposito > 0 ) {
                    saldo += ValorDeposito;
                    System.out.printf("Depósito de R$ %.2f realizado com sucesso!%n", ValorDeposito);
                 } else {
                    System.out.printf("Valor inválido! O depósito deve ser maior que zero.");
                    break;

                    case 3:
                 // Sacar dinheiro
                 System.out.printf("Digite o balor a sacar: R$ ");
                 double ValorSaque = scanner.nextDouble();
                 If (ValorSaque > 0) {
                    saldo -= ValorSaque;
                    System.out.printf("Saque de R$ %2.f realizado com sucesso!%n" , Valorsaque);
                 } else {
                    System.out.println("Saldo insuficiente para realizar saque.")
                 }
                } else {
                    System.out.println("Valor inválido! O saque deve ser maior que zero.");
                }
                break;

                case 4:
                    // Sair
                    System.out.println("Saindo...Obrigado por usar o caixa eletrônico!");
                    break;

                default:
                    System.out.println("Opção Inválida! Tente novamente.");
        }

    System.out.println(); //linha em branco para melhor legibilidade
    while(opcao!=4);

    scanner.close();
    }
}
