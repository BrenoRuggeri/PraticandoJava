package LacosRepeticoes;

public class Ex4 {
    public static void main(String[] args) {
        
        int numDigitado = 0;
        int fatorial = 1;
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Digite um número: ");
        numDigitado = scanner.nextInt();

       
        for (int i = numDigitado; i > 0; i--) {
            fatorial *= i;
        }
        System.out.println("O fatorial de " + numDigitado + " é: " + fatorial);
    }
}