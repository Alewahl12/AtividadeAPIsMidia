package adapters;

import externo.InstagramAPI;
import unificado.Conteudo;
import unificado.ISocialMediaAdapter;
import unificado.ResultadoPublicacao;

public class InstagramAdapter implements ISocialMediaAdapter {
    private InstagramAPI api;
    private long authToken;

    public InstagramAdapter(InstagramAPI api, long authToken) {
        this.api = api;
        this.authToken = authToken;
    }

    @Override
    public void autenticar() {
        api.conectar(authToken);
    }

    @Override
    public ResultadoPublicacao postar(Conteudo conteudo) {
        try {
            // Tradução: "Conteudo" -> API do Instagram (imagem + legenda)
            if (conteudo.getPathImagem() == null) {
                return new ResultadoPublicacao(false, null, "Instagram requer uma imagem.");
            }
            String url = api.publicarFoto(conteudo.getPathImagem(), conteudo.getTextoPrincipal(), authToken);
            return new ResultadoPublicacao(true, url, "Foto publicada no Instagram.");
        } catch (Exception e) {
            return new ResultadoPublicacao(false, null, "Falha no Instagram: " + e.getMessage());
        }
    }
}