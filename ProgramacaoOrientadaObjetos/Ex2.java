package ProgramacaoOrientadaObjetos;

class Livro{
    private String titulo;
    private String autor;
    private int qtdPg;

    public Livro(String titulo, String autor, int qtdPg) {
        this.titulo = titulo;
        this.autor = autor;
        this.qtdPg = qtdPg;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getQtdPg() {
        return qtdPg;
    }

    public void setQtdPg(int qtdPg) {
        this.qtdPg = qtdPg;
    }
    
       void exibirResumo() {
        System.out.printf("\"%s\" de %s com %d páginas%n", titulo, autor, qtdPg);
    }
    
}

public class Ex2 {
    public static void main(String[] args) {
        
        Livro livro1 = new Livro("1984", "George Orwell", 328);
        livro1.exibirResumo();
    
    }
}