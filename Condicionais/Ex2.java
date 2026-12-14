package Condicionais;

public class Ex2 {
    public static void main(String[] args) {
        
        int media = 7;

        if(media >= 7) {
            System.out.println("Aprovado");
        } else if(media >= 5 && media < 7) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }

    }
}