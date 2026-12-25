package ProgramacaoOrientadaObjetosII;

class Reserva{

    public void reservar(){
        System.out.println("Reserva realizada com sucesso!");
    }

    public void reservar(String data){
        System.out.println("Reserva realizada para a data: " + data);
    }

    public void reservar(String data, int qtdPessoas){
        System.out.println("Reserva realizada para a data: " + data + " para " + qtdPessoas + " pessoas.");
    }
}

class ReservaVip extends Reserva{

    @Override
   public void reservar(){
        System.out.println("Reserva VIP confirmada com atendimento exclusivo");
    }
}

public class Ex7 {
    public static void main(String[] args) {
        Reserva reserva = new Reserva();
        reserva.reservar();
        reserva.reservar("2024-06-15");
        reserva.reservar("2024-06-15", 4);

        ReservaVip reservaVip = new ReservaVip();
        reservaVip.reservar();
    }
}