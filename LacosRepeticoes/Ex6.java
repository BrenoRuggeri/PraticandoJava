package LacosRepeticoes;

public class Ex6 {
    public static void main(String[] args) {

        int tentativas = 0;
        int senha = 1234;
        int senhaDigitada = 0;

        while(tentativas < 3) {
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            System.out.print("Digite a senha: ");
            senhaDigitada = scanner.nextInt();
            tentativas++;

            if (senhaDigitada == senha) {
                System.out.println("Acesso permitido!");
                break;
            } else {
                System.out.println("Senha incorreta. Tentativa " + tentativas + " de 3.");
            }
        }




    }
}