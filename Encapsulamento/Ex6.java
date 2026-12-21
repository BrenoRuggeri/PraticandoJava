package Encapsulamento;

class Conta{
    private String titular;
    private double saldo;

    public Conta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
            System.out.println("Saldo Atualizado: " + this.saldo);
        } else {
            System.out.println("Valor de depósito inválido");
        }
    }

    public void sacar(double valor){
        if(valor <= this.saldo){
            this.saldo -= valor;
            System.out.println("Saldo Atualizado: " + this.saldo);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public void exibirSaldo(){
        System.out.println("Saldo Atual: " + this.saldo);
    }
}

public class Ex6 {
    public static void main(String[] args) {
        Conta conta = new Conta("João", 1000);
        conta.depositar(500);
        conta.sacar(200);
        conta.exibirSaldo();
    }
}