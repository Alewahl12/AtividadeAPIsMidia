package adapters;

import externo.TwitterAPI;
import unificado.Conteudo;
import unificado.ISocialMediaAdapter;
import unificado.ResultadoPublicacao;

public class TwitterAdapter implements ISocialMediaAdapter {
    private TwitterAPI api; // A API externa (Adaptee)
    private String apiKey;

    public TwitterAdapter(TwitterAPI api, String apiKey) {
        this.api = api;
        this.apiKey = apiKey;
    }

    @Override
    public void autenticar() {
        api.autenticar(apiKey);
    }

    @Override
    public ResultadoPublicacao postar(Conteudo conteudo) {
        try {
            // Tradução: Nossa "Conteudo" -> API do Twitter (só texto)
            String textoTweet = conteudo.getTextoPrincipal();
            if (textoTweet.length() > 280) {
                textoTweet = textoTweet.substring(0, 280);
            }
            String url = api.tweetar(textoTweet, apiKey);
            return new ResultadoPublicacao(true, url, "Tweet publicado com sucesso.");
        } catch (Exception e) {
            return new ResultadoPublicacao(false, null, "Falha no Twitter: " + e.getMessage());
        }
    }
}