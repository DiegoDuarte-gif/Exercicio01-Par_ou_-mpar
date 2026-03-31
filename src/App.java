// Nome: Diego Ferreira Duarte
// Matrícula: 1261933438
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if  (numero % 2 == 0) System.out.println("Esse número é par"); else
            System.out.println("Esse número é ímpar");
        scanner.close();
}}
