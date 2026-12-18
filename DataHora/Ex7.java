package DataHora;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Ex7 {
    public static void main(String[] args) {
        
        System.out.println("Digite a data de vencimento (no formato dd/MM/yyyy): ");
        Scanner scanner = new Scanner(System.in);
        LocalDate dataVencimento = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        
        System.out.println("Digite o periodo de antecedência: ");
        long diasAntes = scanner.nextLong();
        scanner.close();
    
        LocalDate dataLembrete = dataVencimento.minusDays(diasAntes);
        System.out.println("Data do Lembrete: " + dataLembrete.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));


        



    }

}