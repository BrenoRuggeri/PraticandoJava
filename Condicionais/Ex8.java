package Condicionais;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        
        int l1, l2, l3;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor do primeiro lado: ");
        l1 = sc.nextInt();
        System.out.print("Digite o valor do segundo lado: ");
        l2 = sc.nextInt();
        System.out.print("Digite o valor do terceiro lado: ");
        l3 = sc.nextInt();
        sc.close();
        if(l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
            System.out.println("Os lados formam um triângulo válido.");
        } else {
            System.out.println("Os lados não formam um triângulo válido.");
        }
    }
}



