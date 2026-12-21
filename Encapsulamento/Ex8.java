package Encapsulamento;

import java.util.Scanner;
import java.util.ArrayList;

class Estudante{
    private String login;
    private String senha;

    public Estudante(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }

    public void validarSenha(String senha){
        if(this.senha.equals(senha)){
            System.out.println("Senha correta");
        }
        else {
            System.out.println("Senha incorreta");
        }
    }

    public String getSenha() {
        return senha;
    }

}

public class Ex8 {
    public static void main(String[] args) {
        
        int tentativas = 2;
        Scanner scanner = new Scanner(System.in);
        Estudante estudante = new Estudante("joao", "1234");

        while(tentativas >= 0){
            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine();
            estudante.validarSenha(senha);
            
            if(senha.equals(estudante.getSenha())){
                System.out.println("Acesso liberado");
                break;
            }else{
                System.out.println("Tentativas restantes: " + tentativas);
                tentativas--;
            }
        }

    }
}