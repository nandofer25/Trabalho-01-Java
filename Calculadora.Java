import java.util.Scanner;

public class Calculadora { 

  public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);

   System.out.println("Digite o primeiro valor: ");
   double valorUm = scanner.nextDouble(); 

   System.out.println("Digite a operador(+,-,*,/): ");
   String operador = scanner.next();

   System.out.println("Digite o segundo valor: ");
   double valorDois = scanner.nextDouble();

  
   Double resultado =  realizaCalculo(valorUm, valorDois, operador);

if (resultado != null) {
  System.out.println("Resultado: " + resultado);
}
 scanner.close();
 }
  public static Double realizaCalculo(Double ValorUm, Double ValorDois, String operacao) { 
    switch (operacao){
   case"+":
    return ValorUm + ValorDois;
  
   case"-":
    return ValorUm - ValorDois;  
  
   case"*":
    return ValorUm * ValorDois;
  
   case"/":
    if(ValorDois == 0){
    System.out.println("Erro: Divisão por zero!");
    return null;
   }
  return ValorUm / ValorDois;
    default:
     System.out.println("Erro: Operador invalido!");
    return null;
 }
} 


