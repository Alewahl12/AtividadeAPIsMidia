package unificado;

// Um único objeto que pode conter dados para qualquer plataforma.
public class Conteudo {
    private String textoPrincipal;
    private String tituloArtigo;
    private String pathImagem;

    // Getters e Setters (omitidos por brevidade)
    public String getTextoPrincipal() { return textoPrincipal; }
    public String getTituloArtigo() { return tituloArtigo; }
    public String getPathImagem() { return pathImagem; }

    public Conteudo(String texto) {
        this.textoPrincipal = texto;
    }

    public Conteudo(String texto, String pathImagem, String titulo) {
        this.textoPrincipal = texto;
        this.pathImagem = pathImagem;
        this.tituloArtigo = titulo;
    }
}