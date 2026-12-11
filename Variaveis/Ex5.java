import java.math.BigDecimal;
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {

        String titulo = "Senhor dos Anéis";
        String autor = "J.R.R. Tolkien";
        int numeroPaginas = 1178;
        BigDecimal preco = new BigDecimal("59.90");
        char categoria = 'F';
        
        String categoriaDescricao;

        if(categoria == 'F') {
            categoriaDescricao = "Ficção";
        } else if(categoria == 'N') {
            categoriaDescricao = "Não-Ficção";
        } else {
            categoriaDescricao = "Desconhecida";
        }

        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de Páginas: " + numeroPaginas);
        System.out.println("Preço: " + preco);
        System.out.println("Categoria: " + categoriaDescricao);
        
    }
}