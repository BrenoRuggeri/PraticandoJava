package ProgramacaoOrientadaObjetosII;

interface Imprimivel{

    void imprimir();
}

class Relatorio implements Imprimivel{

    String titulo;
    String mensage;

    Relatorio(String titulo, String mensage){
        this.titulo = titulo;
        this.mensage = mensage;
    }

    @Override
    public void imprimir() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Mensagem: " + mensage);
    }
}

public class Ex8 {
    public static void main(String[] args) {
        Relatorio relatorio = new Relatorio("Relatório de Vendas", "Total de vendas: R$ 5000,00");
        relatorio.imprimir();
    }
}