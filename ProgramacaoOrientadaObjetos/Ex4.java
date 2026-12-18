package ProgramacaoOrientadaObjetos;

class Sensor{

    private String local;
    private double temperatura;

    public Sensor(String local, double temperatura) {
        this.local = local;
        this.temperatura = temperatura;
    }

    public void alerta() {
        if (this.temperatura > 37.5) {
        System.out.println("Alerta: Temperatura acima do limite");
        }
    }

    public void exibirInformacoes() {
        System.out.printf("Sensor no local: %s \nTemperatura: %.2f°C%n", local, temperatura);
        alerta();
    }

}

public class Ex4 {
    public static void main(String[] args) {
        Sensor sensor1 = new Sensor("Quarto", 38.0);
        Sensor sensor2 = new Sensor("Sala", 36.5);

        sensor1.exibirInformacoes();
        sensor2.exibirInformacoes();
    }
}