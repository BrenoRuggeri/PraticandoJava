package DataHora;

import java.time.Duration;
import java.time.LocalTime;

public class Ex3 {
    public static void main(String[] args) {

        LocalTime primeiraAtividade = LocalTime.of(14, 30);
        LocalTime segundaAtividade = LocalTime.of(16, 45);

        Duration duracao = Duration.between(primeiraAtividade, segundaAtividade);

        System.out.println("Duração entre as atividades: " + duracao.toHours() + " horas e " + duracao.toMinutesPart() + " minutos.");
    }
}