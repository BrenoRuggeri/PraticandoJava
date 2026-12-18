package ProgramacaoOrientadaObjetos;

class Estoque{

    private String nome;
    private int quantidade;

    public Estoque(String nome, int quantidade){
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void vender(int quantidadeVendida){
        if(quantidadeVendida <= quantidade){
            quantidade -= quantidadeVendida;
            System.out.println("Venda realizada. Quantidade restante: " + quantidade);
        } else {
            System.out.println("Quantidade insuficiente. Quantidade atual: " + quantidade);
        }
    }
}

public class Ex8 {
    public static void main(String[] args) {
        Estoque estoque = new Estoque("Produto A", 10);
        estoque.vender(5);
        estoque.vender(6);
    }
}