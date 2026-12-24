package ProgramacaoOrientadaObjetosII;

class Midia{
    private String titulo;
    private int ano;

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public void geraCodigo() {
        String codigo = "Código: LIB-" + titulo.substring(0, 3) + ano;
        System.out.println(codigo);
    }

}

class Livro extends Midia{
    private String autor;

    public Livro(String titulo, int ano, String autor) {
        super(titulo, ano);
        this.autor = autor;
    }

    @Override
    public void geraCodigo() {
        String codigo = "Código: LIV-" + autor.substring(0, 3) + getAno() + "|" + 
        "Livro: " + getTitulo() + "-" + "Autor: " + autor;
        System.out.println(codigo);
    }
}

class Revista extends Midia{
    private String edicao;

    public Revista(String titulo, int ano, String edicao) {
        super(titulo, ano);
        this.edicao = edicao;
    }

    @Override
    public void geraCodigo() {
        String codigo = "Código: REV-" + edicao.substring(0, 3) + getAno() + "|" + 
        "Revista: " + getTitulo() + "-" + "Edição: " + edicao;
        System.out.println(codigo);
    }
}

class Ebook extends Midia{
    private String formato;

    public Ebook(String titulo, int ano, String formato) {
        super(titulo, ano);
        this.formato = formato;
    }

    @Override
    public void geraCodigo() {
        String codigo = "Código: EBO-" + formato.substring(0, 3) + getAno() + "|" + 
        "Ebook: " + getTitulo() + "-" + " Formato: " + formato;
        System.out.println(codigo);
    }
}

public class Ex3 {
    public static void main(String[] args) {
        Livro livro = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        livro.geraCodigo();

        Revista revista = new Revista("Veja", 2023, "1234");
        revista.geraCodigo();

        Ebook ebook = new Ebook("O Senhor dos Anéis", 1954, "PDF");
        ebook.geraCodigo();
    }
}