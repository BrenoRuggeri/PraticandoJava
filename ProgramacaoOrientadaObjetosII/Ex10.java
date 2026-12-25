package ProgramacaoOrientadaObjetosII;

interface Controlavel{

    void ligar();
    void desligar();

}

class Luz implements Controlavel{

    boolean ligada;

    Luz(boolean ligada){
        this.ligada = false;
    }

    @Override
    public void ligar() {
        ligada = true;
        System.out.println("Luz ligada.");
    }

    @Override
    public void desligar() {
        ligada = false;
        System.out.println("Luz desligada.");
    }
                        
}

class ArCondicionado implements Controlavel{

    boolean ligado;

    ArCondicionado(boolean ligado){
        this.ligado = false;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado.");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado.");
    }
}

public class Ex10 {
    public static void main(String[] args) {
        Controlavel luz = new Luz(false);
        luz.ligar();
        luz.desligar();

        Controlavel arCondicionado = new ArCondicionado(false);
        arCondicionado.ligar();
        arCondicionado.desligar();
    }
}