package unificado;

public class ResultadoPublicacao {
    private final boolean sucesso;
    private final String urlPostagem;
    private final String mensagem;

    public ResultadoPublicacao(boolean sucesso, String url, String msg) {
        this.sucesso = sucesso;
        this.urlPostagem = url;
        this.mensagem = msg;
    }

    @Override
    public String toString() {
        return "Resultado: " + (sucesso ? "Sucesso" : "Falha") +
                " | Mensagem: " + mensagem +
                " | URL: " + (urlPostagem != null ? urlPostagem : "N/A");
    }
}