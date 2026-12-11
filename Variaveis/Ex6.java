public class Ex6 {
    public static void main(String[] args) {
        
        double preco = 200.01;

        if(preco <= 50) {
            System.out.println("Categoria do Produto: Econômico");
        } else if(preco >50 && preco <= 200) {
            System.out.println("Categoria do Produto: Intermediário");
        } else {
            System.out.println("Categoria do Produto: Premium");
        }

    }
}