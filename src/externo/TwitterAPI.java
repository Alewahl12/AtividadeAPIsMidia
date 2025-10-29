package externo;

// API 1: Requer uma chave de API e envia apenas texto.
public class TwitterAPI {
    public void autenticar(String apiKey) {
        System.out.println("[TwitterAPI] Autenticado com a chave: " + apiKey.substring(0, 5) + "...");
    }

    public String tweetar(String texto, String apiKey) {
        if (apiKey == null) throw new IllegalArgumentException("API Key nula");
        System.out.println("[TwitterAPI] Publicando tweet: '" + texto + "'");
        return "https://twitter.com/user/post/12345";
    }
}