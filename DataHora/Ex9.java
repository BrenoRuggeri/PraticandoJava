package DataHora;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Ex9 {
    public static void main(String[] args) {

        ZonedDateTime hora = ZonedDateTime.now();
        ZonedDateTime horaSydney = hora.withZoneSameInstant(ZoneId.of("Australia/Sydney"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        System.out.println("Hora atual: " + hora.format(formatter));
        System.out.println("Hora atual em Sydney: " + horaSydney.format(formatter));


    }
}