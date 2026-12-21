package Encapsulamento;

class Aluno{
    private String nome;
    private int pontos;
    private int nivel;

    public Aluno(String nome, int pontos, int nivel) {
        this.nome = nome;
        this.pontos = pontos;
        this.nivel = nivel;
    }

    public void ganharPontos(int pontosGanhos) {
        this.pontos += pontosGanhos;
    }

    public void determinaNivel() {

        if(this.pontos > 100){
            this.nivel = 1;
        }
        if(this.pontos > 200){
            this.nivel = 2;
        }
        if(this.pontos > 300){
            this.nivel = 3;
        }
    }

    public void exibirStatus(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Pontos: " + this.pontos);
        System.out.println("Nivel: " + this.nivel);
    }

}

public class Ex9 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", 150, 1);
        aluno.ganharPontos(100);
        aluno.determinaNivel();
        aluno.exibirStatus();
    }
}