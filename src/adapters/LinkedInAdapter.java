package adapters;

import externo.LinkedInAPI;
import unificado.Conteudo;
import unificado.ISocialMediaAdapter;
import unificado.ResultadoPublicacao;

public class LinkedInAdapter implements ISocialMediaAdapter {
    private LinkedInAPI api;
    private String email;
    private String senha;
    private String credencialSessao;

    public LinkedInAdapter(LinkedInAPI api, String email, String senha) {
        this.api = api;
        this.email = email;
        this.senha = senha;
    }

    @Override
    public void autenticar() {
        // A autenticação do LinkedIn retorna uma credencial de sessão
        this.credencialSessao = api.login(email, senha);
    }

    @Override
    public ResultadoPublicacao postar(Conteudo conteudo) {
        try {
            // Tradução: "Conteudo" -> API do LinkedIn (título + corpo)
            if (conteudo.getTituloArtigo() == null) {
                return new ResultadoPublicacao(false, null, "LinkedIn requer um título de artigo.");
            }
            boolean sucesso = api.submeterArtigo(conteudo.getTituloArtigo(), conteudo.getTextoPrincipal(), credencialSessao);
            if (sucesso) {
                return new ResultadoPublicacao(true, "https://linkedin.com/feed/...", "Artigo compartilhado no LinkedIn.");
            } else {
                return new ResultadoPublicacao(false, null, "Falha ao compartilhar no LinkedIn.");
            }
        } catch (Exception e) {
            return new ResultadoPublicacao(false, null, "Falha no LinkedIn: " + e.getMessage());
        }
    }
}