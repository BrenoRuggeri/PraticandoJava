package DataHora;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ex6 {
    public static void main(String[] args) {
        
        System.out.println("Digite a data previamente cadastrada (no formato dd/MM/yyyy): ");
        Scanner scanner = new Scanner(System.in);
        LocalDate dataCadastrada = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        scanner.close();
        LocalDate dataAtual = LocalDate.now();

        if(dataCadastrada.isBefore(dataAtual)) {
            System.out.println("O evento ja ocorreu");
        } else {
            System.out.println("O evento ainda vai ocorrer");
        }
    }

}