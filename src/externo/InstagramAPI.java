package externo;

// API 2: Requer um Token, prioriza imagem e uma legenda.
public class InstagramAPI {
    public boolean conectar(long authToken) {
        System.out.println("[InstagramAPI] Conectado com o Token: " + authToken);
        return true;
    }

    public String publicarFoto(String imagemPath, String legenda, long authToken) {
        if (authToken == 0) throw new SecurityException("Token inválido");
        System.out.println("[InstagramAPI] Publicando foto '" + imagemPath + "' com legenda: '" + legenda + "'");
        return "https://instagram.com/p/AbCdEfG123/";
    }
}