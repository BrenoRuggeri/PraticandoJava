package DataHora;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Ex8 {
    public static void main(String[] args) {

        ZonedDateTime agora = ZonedDateTime.now(java.time.ZoneId.of("Asia/Tokyo"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Data e hora atual em Tóquio: " + agora.format(formatter));

    }
}