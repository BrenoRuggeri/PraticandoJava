package LacosRepeticoes;
import java.util.Scanner;


public class Ex7 {
    public static void main(String[] args) {

        String nomeDigitado;
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Digite seu nome: ");
            nomeDigitado = scanner.nextLine();

            if(nomeDigitado.length() < 3){
                System.out.println("Nome inválido. Digite um nome com pelo menos 3 caracteres.");
            } else {
                System.out.println("Nome: " + nomeDigitado + " cadastrado com sucesso!");
                break;
            }
            

        }

    }
}