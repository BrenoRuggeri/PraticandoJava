package ProgramacaoOrientadaObjetosII;

class Notificacao{

    public void enviarNotificacao(String mensagem){
        System.out.println("Notificação enviada: " + mensagem);
    }

    public void enviarNotificacao(String mensagem, String destinatario){
        System.out.println("Notificação enviada para " + destinatario + ": " + mensagem);
    }

    public void enviarNotificacao(String mensagem, String destinatario, int vezes){
        for(int i = 0; i < vezes; i++){
            System.out.println("Notificação enviada para " + destinatario + ": " + mensagem);
        }
    
    }
}

public class Ex6 {
    public static void main(String[] args) {
        Notificacao notificacao = new Notificacao();

        notificacao.enviarNotificacao("Pagamento realizado com sucesso!");
        notificacao.enviarNotificacao("Pagamento realizado com sucesso!", "João");
        notificacao.enviarNotificacao("Pagamento realizado com sucesso!", "Maria", 3);
    }
}