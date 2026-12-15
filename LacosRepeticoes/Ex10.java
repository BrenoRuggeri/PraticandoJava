package LacosRepeticoes;
import java.util.ArrayList;
import java.util.List;

public class Ex10 {
    public static void main(String[] args) {

        List <String> listaConvidados = new ArrayList<>();

        while(true){
            String nomeConvidado = System.console().readLine("Digite o nome do convidado (ou 'fim' para encerrar): ");

            if(nomeConvidado.equalsIgnoreCase("fim")){
                System.out.println("Encerrando o programa.");
                break;
            }

            listaConvidados.add(nomeConvidado);
            System.out.println("Nome: " + nomeConvidado + " registrado com sucesso!");
        }

        System.out.println("Lista de convidados:");
        for(String nome : listaConvidados){
            System.out.println("- " + nome);
        }

    }
}