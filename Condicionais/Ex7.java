package Condicionais;

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {

        double valorEmprestimo;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor do empréstimo: ");
        valorEmprestimo = sc.nextDouble();
        sc.close();

        if(valorEmprestimo >= 1000 && valorEmprestimo <= 5000) {
            System.out.println("Valor do empréstimo dentro do limite permitido.");
        } else {
            System.out.println("Valor do empréstimo fora do limite permitido.");
        }
    }
}
