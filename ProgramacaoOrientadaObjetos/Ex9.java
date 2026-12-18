package ProgramacaoOrientadaObjetos;

class Multa{

    private String titulo;
    private int diasAtraso;

    public Multa(String titulo, int diasAtraso){
        this.titulo = titulo;
        this.diasAtraso = diasAtraso;
    }

    public double cobrarMulta(){
        double valorMulta = diasAtraso * 2.50;
        return valorMulta;
    }

    public void exbirDetalhes(){
        System.out.println("Dias de atraso: " + diasAtraso);
        System.out.println("Título: " + titulo);
        System.out.println("Valor da multa: R$ " + cobrarMulta());
    }
}

public class Ex9 {
    public static void main(String[] args) {
        Multa multa = new Multa("Livro A", 5);
        multa.exbirDetalhes();
    }
       
}

