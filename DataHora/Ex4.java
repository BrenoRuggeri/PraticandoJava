package DataHora;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Ex4 {
    public static void main(String[] args) {

     System.out.println("Digite a data de inicio (no formato dd/MM/yyyy): ");
     Scanner scanner = new Scanner(System.in);
     LocalDate dataInicio = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
     System.out.println("Digite o prazo estimado (em dias): ");
     long prazo = scanner.nextLong();
     scanner.close();
     LocalDate dataFim = dataInicio.plusDays(prazo);
     System.out.println("A data de término estimada é: " + dataFim.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

    }
}