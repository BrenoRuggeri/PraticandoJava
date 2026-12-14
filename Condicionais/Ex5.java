package Condicionais;

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        
        double valorCompra;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor da compra: ");
        valorCompra = sc.nextDouble();
        sc.close();

        if(valorCompra >= 100) {
            System.out.println("Desconto aplicado: 10%");
            valorCompra *= 0.9;
        }else{
            System.out.println("Nenhum desconto aplicado.");
        }

        System.out.println("Valor final da compra: " + valorCompra);

    }
}