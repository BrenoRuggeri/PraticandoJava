package LacosRepeticoes;
import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {

        int contPositivos = 0;
        int contNegativos = 0;
        String captura;

        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Digite um número (ou 'fim' para encerrar): ");
            captura = scanner.nextLine();

            if(captura.equalsIgnoreCase("fim")){
                System.out.println("Encerrando o programa.");
                break;
            }

            if(Integer.parseInt(captura) < 0){
                contNegativos++;
                System.out.println("Número negativo registrado.");
            } else {
                contPositivos++;
                System.out.println("Número: " + Integer.parseInt(captura) + " registrado com sucesso!");
            }
        }

        System.out.println("Total de números positivos: " + contPositivos);
        System.out.println("Total de números negativos: " + contNegativos);

    }
}