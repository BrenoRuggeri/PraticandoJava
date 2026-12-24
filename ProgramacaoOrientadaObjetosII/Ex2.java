package ProgramacaoOrientadaObjetosII;

class Pessoa{
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void exibirDados(){
        System.out.println("Nome: " + nome + ", Idade: " + idade);
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}

class Aluno extends Pessoa{
    private int nota;

    public Aluno(String nome, int idade, int nota) {
        super(nome, idade);
        this.nota = nota;
    }

    @Override
    public void exibirDados(){
        System.out.println("Nome: " + getNome() + ", Idade: " + getIdade() + ", Nota: " + nota);
    }
}

class Professor extends Pessoa{
    private String disciplina;

    public Professor(String nome, int idade, String disciplina) {
        super(nome, idade);
        this.disciplina = disciplina;
    }

    @Override
    public void exibirDados(){
        System.out.println("Nome: " + getNome() + ", Idade: " + getIdade() + ", Disciplina: " + disciplina);
    }
}

public class Ex2 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", 20, 9);
        aluno.exibirDados();

        Professor professor = new Professor("Maria", 40, "Matemática");
        professor.exibirDados();
    }
}


