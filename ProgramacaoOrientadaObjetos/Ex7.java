package ProgramacaoOrientadaObjetos;

class Tarefa{
    String descricao;
    boolean status;

    public Tarefa(String descricao, boolean status) {
        this.descricao = descricao;
        this.status = status;
    }

    public void exibirTarefa() {
        System.out.println( "Tarefa: " + descricao + " -" + " Status: " + (status ? "Concluída" : "Pendente"));
    }
}

public class Ex7 {
    public static void main(String[] args) {
        Tarefa tarefa = new Tarefa("Estudar Java", false);
        tarefa.exibirTarefa();
    }
}