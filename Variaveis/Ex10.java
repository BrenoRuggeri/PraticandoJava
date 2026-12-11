public class Ex10 {
    public static void main(String[] args) {

        double consumoMedio = 12.5; 
        double capacidadeTanque = 50; 
        double combustivelAtual = 20; 
        double distanciaViagem = 200; 

        double autonomiaMaxima = consumoMedio * capacidadeTanque;
        double autonomiaAtual = consumoMedio * combustivelAtual;

        System.out.println("Autonomia máxima: " + autonomiaMaxima + " km");
        System.out.println("Autonomia atual: " + autonomiaAtual + " km");

        if (autonomiaAtual >= distanciaViagem) {
            System.out.println("Você pode realizar a viagem sem reabastecer.");
        } else {
            System.out.println("Você precisará reabastecer antes de completar a viagem.");
        }
       

    
    }
}
