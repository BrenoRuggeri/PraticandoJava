package Condicionais;
import java.util.Scanner;


public class Ex10 {
    public static void main(String[] args) {
        
        int codAcesso = 2023;
        int nivelPermissao = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o código de acesso: ");
        codAcesso = scanner.nextInt();
        System.out.print("Digite o nível de permissão: ");
        nivelPermissao = scanner.nextInt();
        scanner.close();
        
        if (codAcesso != 2023 && nivelPermissao < 3) {
            System.out.println("Acesso negado");
        } else {
            System.out.println("Acesso permitido. Bem-vindo ao sistema!");
        }
    }
}