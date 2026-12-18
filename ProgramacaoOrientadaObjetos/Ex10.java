package ProgramacaoOrientadaObjetos;

import java.util.ArrayList;
import java.util.List;

class Carrinho {
    String nome;
    double preco;
    int quantidade;
 
    double calcularTotal() {
        return preco * quantidade;
    }
}

public class Ex10 {
    public static void main(String[] args) {

        List<Carrinho> carrinhos = new ArrayList<>();

        Carrinho c1 = new Carrinho();
        c1.nome = "Produto 1";
        c1.preco = 10.0;
        c1.quantidade = 2;
        carrinhos.add(c1);

        Carrinho c2 = new Carrinho();
        c2.nome = "Produto 2";
        c2.preco = 5.0;
        c2.quantidade = 3;
        carrinhos.add(c2);

        double total = 0;
        for (Carrinho c : carrinhos) {
            total += c.calcularTotal();
        }
        System.out.println("Total do carrinho: " + total);
    }        
}
