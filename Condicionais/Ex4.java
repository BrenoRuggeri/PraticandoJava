package Condicionais;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

        int num1, num2;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();
        sc.close();

        if(num1 > num2) {
            System.out.println("O primeiro número é maior que o segundo.");
        } else if(num2 > num1) {
            System.out.println("O segundo número é maior que o primeiro.");
        } else {
            System.out.println("Os dois números são iguais.");
        }

    }
}