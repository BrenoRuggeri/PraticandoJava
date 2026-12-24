package ProgramacaoOrientadaObjetosII;

class Aluno{
    private String nome;
    private String tipo;

    public Aluno(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public void identificar() {
        System.out.println("Nome: " + nome + ", Tipo: " + tipo);
    }

}

class Bolsista extends Aluno{

    public Bolsista(String nome) {
        super(nome, "Bolsista");
    }

}

public class Ex1 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", "Regular");
        aluno.identificar();

        Bolsista aluno2 = new Bolsista("Maria");
        aluno2.identificar();
        
    }
}