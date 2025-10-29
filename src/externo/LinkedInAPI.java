package externo;

// API 3: Requer credenciais, prioriza um "artigo" (título + conteúdo).
public class LinkedInAPI {
    private String credencialSessao;

    public String login(String email, String senha) {
        System.out.println("[LinkedInAPI] Logado como: " + email);
        this.credencialSessao = email + ":" + senha.hashCode();
        return this.credencialSessao;
    }

    public boolean submeterArtigo(String titulo, String corpo, String credencial) {
        if (credencial == null || !credencial.equals(this.credencialSessao)) return false;
        System.out.println("[LinkedInAPI] Compartilhando artigo: '" + titulo + "'");
        return true;
    }
}