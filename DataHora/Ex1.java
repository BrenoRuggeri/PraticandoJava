package DataHora;
import java.time.LocalDate; 
import java.time.LocalTime;


public class Ex1 {
    public static void main(String[] args) {

        LocalDate dataAtual = LocalDate.now();
        System.out.println("Data atual: " + dataAtual);

        LocalTime horaAtual = LocalTime.now();
        System.out.println("Hora atual: " + horaAtual);

    }
}