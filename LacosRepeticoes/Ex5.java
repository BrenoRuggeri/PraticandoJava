package LacosRepeticoes;
import java.util.Scanner;


public class Ex5 {
    public static void main(String[] args) {

        int valores [] = new int[5];
        int maior = 0;


        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            valores[i] = scanner.nextInt();
            
        }

        for (int i = 0; i < valores.length; i++) {
            if (valores[i] > maior) {
                maior = valores[i];
            }
        }

        System.out.println("O maior valor digitado é: " + maior);

    }
}
