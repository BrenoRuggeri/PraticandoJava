package LacosRepeticoes;
import java.util.Scanner;


public class Ex9 {
    public static void main(String[] args) {

      int numero = 0;
      Scanner scanner = new Scanner(System.in);

      System.out.print("Digite um número: ");
        numero = scanner.nextInt();

      for(int i = 0; i <= numero; i++){

        if(i % 10 != 5){
            System.out.println(i);
        }

      }
    }
}
