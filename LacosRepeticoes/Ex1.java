package LacosRepeticoes;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        
        int qtdDegraus = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a quantidade de degraus: ");
        qtdDegraus = scanner.nextInt();
        scanner.close();

        for (int i = 0; i < qtdDegraus; i++) {
            System.out.println("Subindo o degrau " + (i + 1));
        }
    }
}