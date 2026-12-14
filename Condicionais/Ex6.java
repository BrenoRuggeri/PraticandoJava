package Condicionais;
import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        
        String diaSemana;

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o dia da semana (em letras minúsculas): ");
        diaSemana = sc.next();
        sc.close();

        switch(diaSemana) {
            case "segunda-feira":
                System.out.println("Dia útil");
                break;
            case "terça-feira":
                System.out.println("Dia útil");
                break;
            case "quarta-feira":
                System.out.println("Dia útil");
                break;
            case "quinta-feira":
                System.out.println("Dia útil");
                break;
            case "sexta-feira":
                System.out.println("Dia útil");
                break;
            case "sábado":
                System.out.println("Final de semana");
                break;
            case "domingo":
                System.out.println("Final de semana");
                break;
            default:
                System.out.println("Dia inválido");
        }
    }
}