package DataHora;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ex5 {
    public static void main(String[] args) {
       

        System.out.println("Digite a data de vencimento (no formato dd/MM/yyyy): ");
        Scanner scanner = new Scanner(System.in);
        LocalDate dataVencimento = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        
        System.out.println("Digite quantos meses quer adcionar a data de vencimento: ");
        long qtdMeses = scanner.nextLong();
        scanner.close();

        LocalDate novaDataVencimento = dataVencimento.plusMonths(qtdMeses);
        System.out.println("A nova data de vencimento é: " + novaDataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));



    }
}