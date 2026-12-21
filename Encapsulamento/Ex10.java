package Encapsulamento;
import java.util.ArrayList;

class Disciplina{
    private String nome;
    private ArrayList<Integer> notas;

    public Disciplina(String nome, ArrayList<Integer> notas) {
        this.nome = nome;
        this.notas = notas;
    }

    public void adicionarNota(int nota) {
        int cont = 0;

        if(nota <0){
            System.out.println("Nota inválida: " + nota);
            cont++;
            System.out.println("Total de notas ignoradas: " + cont);
        }else{
            this.notas.add(nota);
        }
        
        
    }

    public void exibirNotas() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Notas: " + this.notas);
    }

}

public class Ex10 {
    public static void main(String[] args) {
        Disciplina disciplina = new Disciplina("Matemática", new ArrayList<>());
        disciplina.adicionarNota(8);
        disciplina.adicionarNota(9);
        disciplina.adicionarNota(10);
        disciplina.adicionarNota(-5);
        disciplina.exibirNotas();
    }
}
