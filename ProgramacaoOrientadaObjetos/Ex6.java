package ProgramacaoOrientadaObjetos;

class Colaborador{
    private String nome;
    private String cargo;
    int nivelAcesso;

    public Colaborador(String nome, String cargo, int nivelAcesso) {
        this.nome = nome;
        this.cargo = cargo;
        this.nivelAcesso = nivelAcesso;
    }

    void atualizarDados(String novoCargo, int novoNivel) {
        System.out.println("--- Antes da atualização ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Nível de acesso: " + nivelAcesso + "\n");
 
        cargo = novoCargo;
        nivelAcesso = novoNivel;
 
        System.out.println("--- Após atualização ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Nível de acesso: " + nivelAcesso);
    }

}

public class Ex6 {
  public static void main(String[] args) {
        Colaborador colaborador = new Colaborador("Júlia Oliveira", "Desenvolvedor Júnior", 1);
    
        colaborador.atualizarDados("Desenvolvedor Pleno", 2);
    }
}


