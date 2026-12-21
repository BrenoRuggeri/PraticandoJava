package Encapsulamento;

class Produto{
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;

        if(preco < 0) {
            this.preco = 0;
            System.out.println("Preço inválido, definindo como 0.");
        }
    }

    public void dadosProduto() {
        System.out.println("Nome: " + nome + ", Preço: " + preco);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

public class Ex3 {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Laptop", 1500.0);
        Produto produto2 = new Produto("Smartphone", -500.0);
        Produto produto3 = new Produto("Tablet", 800.0);

        produto1.dadosProduto();
        produto2.dadosProduto();
        produto3.dadosProduto();
    }
}