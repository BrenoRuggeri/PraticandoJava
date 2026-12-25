package ProgramacaoOrientadaObjetosII;


abstract class Pagamento{

    double pagamento;

    Pagamento(double pagamento){
        this.pagamento = pagamento;
    }

    public abstract void confirmarPagamento();

}

class CartaoCredito extends Pagamento{

    CartaoCredito(double pagamento){
        super(pagamento);
    }

    @Override
    public void confirmarPagamento() {
        double taxa = this.pagamento * 0.03;
        System.out.println("Pagamento de R$" + pagamento + " confirmado com cartão de crédito. Taxa aplicada: R$" + taxa);
    }
}

class Boleto extends Pagamento{

    Boleto(double pagamento){
        super(pagamento);
    }

    @Override
    public void confirmarPagamento() {
        double taxa = this.pagamento * 0.01;
        System.out.println("Pagamento de R$" + pagamento + " confirmado com boleto. Taxa aplicada: R$" + taxa);
    }
}

class Pix extends Pagamento{

    Pix(double pagamento){
        super(pagamento);
    }

    @Override
    public void confirmarPagamento() {
        System.out.println("Pagamento de R$" + pagamento + " confirmado com Pix. Sem taxa aplicada.");
    }
}

public class Ex5 {
    public static void main(String[] args) {
        Pagamento pagamento1 = new CartaoCredito(250.0);
        pagamento1.confirmarPagamento();

        Pagamento pagamento2 = new Boleto(200.0);
        pagamento2.confirmarPagamento();

        Pagamento pagamento3 = new Pix(300.0);
        pagamento3.confirmarPagamento();
    }
    
}