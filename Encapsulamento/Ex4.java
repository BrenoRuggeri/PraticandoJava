package Encapsulamento;

class Usuario{

    private String senha;

    public Usuario(String senha) {
        this.senha = senha;
    }

    public void alterarSenha(String senhaAtual, String novaSenha) {

        if(senhaAtual.equals(null)){
            System.out.println("Digite sua senha atual para poder trocar sua senha");
        }
        if(!senhaAtual.equals(this.senha)){
            System.out.println("Senha atual incorreta");
        }
        if(senhaAtual.equals(this.senha)){
            this.senha = novaSenha;
            System.out.println("Senha alterada com sucesso");
        }

    }
}

public class Ex4 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("1234");
        usuario.alterarSenha("1234", "5678");

        Usuario usuario2 = new Usuario("abcd");
        usuario2.alterarSenha("abfd", "efgh");
    }
}
