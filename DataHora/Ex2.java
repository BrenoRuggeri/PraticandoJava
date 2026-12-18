package DataHora;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Ex2{
    public static void main(String[] args) {


        LocalDate dataAtual = LocalDate.now();
        LocalTime horaAtual = LocalTime.now();
        
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Data Formatada: "
        + dataAtual.format(formatterData));

        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Hora Formatada: "
        + horaAtual.format(formatterHora));
    }
}