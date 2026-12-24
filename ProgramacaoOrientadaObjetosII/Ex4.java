package ProgramacaoOrientadaObjetosII;

abstract class Notificacao{
    
    String destinatario;
    String mensagem;
    
    Notificacao(String destinatario, String mensagem){
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    public abstract void enviar();


}

class Email extends Notificacao{

    String corpo;

    Email(String corpo, String destinatario, String mensagem){
        this.corpo = corpo;
        super(destinatario,mensagem);
    }

    @Override
    public void enviar() {
        
        System.out.println("Enviando Email para: " + destinatario);
        System.out.println("Assunto: " + mensagem);
        System.out.println("Corpo: " + corpo);
    }

}

class Sms extends Notificacao{

    Sms(String destinatario, String mensagem){
        super(destinatario, mensagem);
    }

    @Override
    public void enviar() {
        
        System.out.println("Enviando SMS para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
    }
}

class Push extends Notificacao{

    String titulo;

    Push(String titulo, String destinatario, String mensagem){
        this.titulo = titulo;
        super(destinatario, mensagem);
    }

    @Override
    public void enviar() {
        
        System.out.println("Enviando Push para: " + destinatario);
        System.out.println("Titulo: " + titulo);
        System.out.println("Conteudo: " + mensagem);
    }
}

public class Ex4{
    public static void main(String[] args) {
        
        Email e = new Email("Aproveite nossos descontos", "cliente@teste", "Promoção especial");
        e.enviar();

        Sms s = new Sms("(11) 9999-9999", "Sua fatura foi paga com sucesso !" );
        s.enviar();
    
        Push p = new Push("Novidade", "usuario_app", "Você tem uma mensagem não lida");
        p.enviar();
    }
}
