package Condicionais;
import java.util.Scanner;


public class Ex9 {
    public static void main(String[] args) {
        
        int idade;
        double peso;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a idade: ");
        idade = sc.nextInt();
        System.out.print("Digite o peso: ");
        peso = sc.nextDouble();
        sc.close();

       if(idade >= 18 && idade <= 65 && peso > 50) {
           System.out.println("Doador compatível.");
       } else {
           System.out.println("Doador não compatível.");
           System.out.println("Motivo: Deve ter no mínimo 18 anos, no máximo 65 anos e peso acima de 50 kg.");
       }

    }
}

