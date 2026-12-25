package ProgramacaoOrientadaObjetosII;

interface AcaoBancaria{

    void executar();
}

abstract class OperacaoBancaria implements AcaoBancaria{

    double valor;

    OperacaoBancaria(double valor){
        this.valor = valor;
    }
}

class Deposito extends OperacaoBancaria{

    Deposito(double valor){
        super(valor);
    }

    @Override
    public void executar() {
        System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
    }
}

class Saque extends OperacaoBancaria{

    Saque(double valor){
        super(valor);
    }

    @Override
    public void executar() {
        System.out.println("Saque de R$" + valor + " realizado com sucesso!");
    }
}

public class Ex9 {
    public static void main(String[] args) {
        AcaoBancaria deposito = new Deposito(500.0);
        deposito.executar();

        AcaoBancaria saque = new Saque(200.0);
        saque.executar();
    }
}
