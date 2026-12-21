package Encapsulamento;
import java.util.ArrayList;

class Filme{

    public Filme(String titulo) {
        this.titulo = titulo;
        this.avaliacoes = new ArrayList<>();
    }

    private String titulo;
    private ArrayList<Integer> avaliacoes;

    public void adicionarAvaliacao(int avaliacao){
        this.avaliacoes.add(avaliacao);
    }

    public void exibirAvaliacoes(){
        System.out.println("Avaliações: " + this.avaliacoes);
    }

    public double calcularMediaAvaliacoes(){
        if(this.avaliacoes.isEmpty()){
            return 0.0;
        }
        int soma = 0;
        for(int avaliacao : this.avaliacoes){
            soma += avaliacao;
        }
        return (double) soma / this.avaliacoes.size();
    }

}

public class Ex7 {
    public static void main(String[] args) {
        Filme filme = new Filme("Inception");
        filme.adicionarAvaliacao(5);
        filme.adicionarAvaliacao(4);
        filme.exibirAvaliacoes();
        System.out.println("Média das avaliações: " + filme.calcularMediaAvaliacoes());
        filme.exibirAvaliacoes();
    }
}