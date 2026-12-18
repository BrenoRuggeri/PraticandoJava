package ProgramacaoOrientadaObjetos;

public class Ex1 {
    public static void main(String[] args) {
        
        Produto produto1 = new Produto("Laptop", 4500.00, 10);
        produto1.imprimeRelatorio();
        

    }
}

class Produto {

    private String nome;
    private double preco;
    private int qtd;

    public Produto(String nome, double preco, int qtd) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = qtd;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQtd() {
        return qtd;
    }

    public void imprimeRelatorio() {
        System.out.println("Nome: " + nome);
        System.out.printf("Preço: R$ %.2f\n", preco);
        System.out.println("Quantidade: " + qtd);
    }
}

