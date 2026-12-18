package ProgramacaoOrientadaObjetos;

class Conta{
    private double saldo;

    public Conta(double saldo) {
        this.saldo = saldo;
    }

    public void exibirSaldo() {
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }

    public void zerarSaldo() {
        this.saldo = 0;
    }

}

public class Ex3 {
    public static void main(String[] args) {
        Conta conta1 = new Conta(1000.0);
        conta1.exibirSaldo();
        conta1.zerarSaldo();
        conta1.exibirSaldo();
    }
}