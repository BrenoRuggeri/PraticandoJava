package Encapsulamento;

class Bateria{

    private int nivel;

    public Bateria(int nivel) {
        if(nivel < 0 || nivel > 100){
            System.out.println("Nível de bateria inválido");
        } else {
            this.nivel = nivel;
        }
    }

    public void statusBateria(){
        
        if(nivel <= 20){
            System.out.println("Bateria com nível baixo");
        }
        if(nivel >=21 && nivel <= 79){
            System.out.println("Bateria ok");
        }
        if(nivel >= 80){
            System.out.println("Bateria cheia");
        }
    }

}

public class Ex5 {
    public static void main(String[] args) {
        Bateria bateria = new Bateria(50);
        bateria.statusBateria();
    }
}

