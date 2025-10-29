public class Main {
    public static void main(String[] args) {
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();
        gerenciador.listarPlataformasDisponiveis();
        
        gerenciador.adicionarPlataforma(TipoPlataforma.TWITTER);
        gerenciador.adicionarPlataforma(TipoPlataforma.INSTAGRAM);
        gerenciador.adicionarPlataforma(TipoPlataforma.LINKEDIN);
        
        // Strategy Pattern - troca dinâmica de algoritmo
        System.out.println("\n--- STRATEGY PATTERN ---");
        gerenciador.definirEstrategia(TipoPlataforma.TWITTER);
        
        Conteudo tweetConteudo = new Conteudo("001", "Olá mundo! Testando o sistema integrado.", new String[]{"tech", "java", "designpatterns"});
        gerenciador.publicarConteudo(tweetConteudo);
        
        gerenciador.definirEstrategia(TipoPlataforma.LINKEDIN);
        Conteudo linkedinConteudo = new Conteudo("002", 
            "Sistema de integração implementado com padrões Adapter e Strategy.");
        gerenciador.publicarConteudo(linkedinConteudo);
        
        System.out.println("\n--- PUBLICAÇÃO MULTIPLATAFORMA ---");
        Conteudo conteudoMulti = new Conteudo("003", "Conteúdo para todas as plataformas!");
        conteudoMulti.setImagem("https://exemplo.com/imagem.jpg");
        gerenciador.publicarEmTodasPlataformas(conteudoMulti);
        
        System.out.println("\n--- VALIDAÇÃO DE CONTEÚDO ---");
        gerenciador.adicionarPlataforma(TipoPlataforma.TIKTOK);
        gerenciador.definirEstrategia(TipoPlataforma.TIKTOK);
        
        Conteudo videoConteudo = new Conteudo("004", "Vídeo viral!");
        videoConteudo.setTipo(TipoConteudo.VIDEO);
        videoConteudo.setVideo("video_dancinha.mp4");
        videoConteudo.setHashtags(new String[]{"viral", "dance", "fun"});
        
        if (gerenciador.validarConteudo(videoConteudo)) {
            gerenciador.publicarConteudo(videoConteudo);
        }
        
        System.out.println("\n--- CONTEÚDO INVÁLIDO ---");
        gerenciador.definirEstrategia(TipoPlataforma.TWITTER);
        
        StringBuilder tweetLongo = new StringBuilder();
        for (int i = 0; i < 50; i++) {
            tweetLongo.append("Este tweet é muito longo para o Twitter! ");
        }
        
        Conteudo tweetInvalido = new Conteudo("005", tweetLongo.toString());
        gerenciador.publicarConteudo(tweetInvalido);
        
        System.out.println("\n--- RELATÓRIO DE ESTATÍSTICAS ---");
        gerenciador.gerarRelatorioEstatisticas();
        
        // Factory Method - criação de objetos
        System.out.println("\n--- FACTORY METHOD ---");
        ISocialMediaAdapter instagramAdapter = SocialMediaAdapterFactory.criarAdapter("instagram");
        
        Conteudo storyContent = new Conteudo("006", "Meu story do Instagram!");
        storyContent.setTipo(TipoConteudo.STORY);
        
        // Adapter Pattern - interface unificada
        Publicacao storyPub = instagramAdapter.publicarConteudo(storyContent);
        System.out.println("Story publicado: " + storyPub.getStatus());
        
        Estatisticas storyStats = instagramAdapter.obterEstatisticas(storyPub.getId());
        System.out.println(storyStats.toString());
    }
}
