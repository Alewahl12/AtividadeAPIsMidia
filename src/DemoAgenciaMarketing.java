import fabrica.SocialMediaFactory;
import unificado.Conteudo;
import unificado.ISocialMediaAdapter;
import unificado.ResultadoPublicacao;
import java.util.HashMap;
import java.util.Map;

public class DemoAgenciaMarketing {
    public static void main(String[] args) {

        // 1. Simulação da Configuração de Ambiente (Tarefa 3)
        Map<String, String> config = new HashMap<>();
        config.put("TWITTER_API_KEY", "minhaChaveSecretaDoTwitter123");
        config.put("INSTAGRAM_AUTH_TOKEN", "9876543210");
        config.put("LINKEDIN_EMAIL", "agencia@marketing.com");
        config.put("LINKEDIN_SENHA", "senhaForte!@#");

        // 2. Criar a Fábrica com a configuração
        SocialMediaFactory factory = new SocialMediaFactory(config);

        // 3. Criar o Gerenciador (Contexto da Strategy)
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();

        // --- Cenário 1: Postar no Twitter ---
        // A Factory cria o Adapter/Strategy
        ISocialMediaAdapter conectorTwitter = factory.criarConector(SocialMediaFactory.Plataforma.TWITTER);
        // O Gerenciador define sua Strategy
        gerenciador.setPlataforma(conectorTwitter);

        Conteudo tweet = new Conteudo("Confira nosso novo artigo sobre Padrões de Projeto! #Java #DesignPatterns");
        ResultadoPublicacao res1 = gerenciador.agendarPublicacao(tweet);
        System.out.println(res1);

        // --- Cenário 2: Postar no Instagram ---
        ISocialMediaAdapter conectorInsta = factory.criarConector(SocialMediaFactory.Plataforma.INSTAGRAM);
        gerenciador.setPlataforma(conectorInsta);

        Conteudo foto = new Conteudo("Nova logo da agência!", "/imgs/nova_logo.png", null);
        ResultadoPublicacao res2 = gerenciador.agendarPublicacao(foto);
        System.out.println(res2);

        // --- Cenário 3: Postar no LinkedIn ---
        ISocialMediaAdapter conectorLinkedIn = factory.criarConector(SocialMediaFactory.Plataforma.LINKEDIN);
        gerenciador.setPlataforma(conectorLinkedIn);

        Conteudo artigo = new Conteudo("Uma análise profunda sobre o impacto do Adapter, Strategy e Factory no desenvolvimento de software.",
                null,
                "Estudo de Caso: Arquitetura de Múltiplos Padrões");
        ResultadoPublicacao res3 = gerenciador.agendarPublicacao(artigo);
        System.out.println(res3);

        // --- Cenário 4: Falha (Instagram sem imagem) ---
        gerenciador.setPlataforma(conectorInsta); // Reutilizando o conector do Insta
        ResultadoPublicacao res4 = gerenciador.agendarPublicacao(tweet); // Tentando postar um "tweet" no Instagram
        System.out.println(res4);
    }
}