import unificado.Conteudo;
import unificado.ISocialMediaAdapter;
import unificado.ResultadoPublicacao;


//O Contexto do padrão Strategy.
//Ele gerencia uma estratégia de publicação (ISocialMediaAdapter).

public class GerenciadorMidiaSocial {
    // O campo que armazena a Estratégia atual
    private ISocialMediaAdapter estrategiaAtual;

    public void setPlataforma(ISocialMediaAdapter estrategia) {
        this.estrategiaAtual = estrategia;
        System.out.println("\n--- Gerenciador configurado para usar: " + estrategia.getClass().getSimpleName() + " ---");
        // Autentica assim que a plataforma é definida
        this.estrategiaAtual.autenticar();
    }

    //Delega a ação de postar para a Estratégia atual.

    public ResultadoPublicacao agendarPublicacao(Conteudo conteudo) {
        if (estrategiaAtual == null) {
            return new ResultadoPublicacao(false, null, "Nenhuma plataforma de mídia social foi definida.");
        }

        System.out.println("Gerenciador: Enviando postagem para " + estrategiaAtual.getClass().getSimpleName() + "...");
        // Delega a chamada para a estratégia (que é um adapter)
        return estrategiaAtual.postar(conteudo);
    }
}