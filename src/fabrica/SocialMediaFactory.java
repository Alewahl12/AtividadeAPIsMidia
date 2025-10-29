package fabrica;

import adapters.InstagramAdapter;
import adapters.LinkedInAdapter;
import adapters.TwitterAdapter;
import externo.InstagramAPI;
import externo.LinkedInAPI;
import externo.TwitterAPI;
import unificado.ISocialMediaAdapter;
import java.util.Map;

public class SocialMediaFactory {

    public enum Plataforma {
        TWITTER, INSTAGRAM, LINKEDIN
    }

    // A configuração de ambiente (API Keys, etc.)
    private final Map<String, String> config;

    public SocialMediaFactory(Map<String, String> config) {
        this.config = config;
    }

    public ISocialMediaAdapter criarConector(Plataforma plataforma) {
        switch (plataforma) {
            case TWITTER:
                // Busca a chave de API da configuração
                String apiKey = config.get("TWITTER_API_KEY");
                if (apiKey == null) throw new IllegalArgumentException("Chave TWITTER_API_KEY não encontrada.");
                return new TwitterAdapter(new TwitterAPI(), apiKey);

            case INSTAGRAM:
                long authToken = Long.parseLong(config.get("INSTAGRAM_AUTH_TOKEN"));
                if (authToken == 0) throw new IllegalArgumentException("Token INSTAGRAM_AUTH_TOKEN inválido.");
                return new InstagramAdapter(new InstagramAPI(), authToken);

            case LINKEDIN:
                String email = config.get("LINKEDIN_EMAIL");
                String senha = config.get("LINKEDIN_SENHA");
                if (email == null || senha == null) throw new IllegalArgumentException("Credenciais do LinkedIn ausentes.");
                return new LinkedInAdapter(new LinkedInAPI(), email, senha);

            default:
                throw new UnsupportedOperationException("Plataforma não suportada.");
        }
    }
}