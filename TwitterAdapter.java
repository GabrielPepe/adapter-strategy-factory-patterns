// Adapter Pattern - adapta TwitterApi para ISocialMediaAdapter
public class TwitterAdapter implements ISocialMediaAdapter {
    private TwitterApi twitterApi;
    private static final String PLATAFORMA = "Twitter";

    public TwitterAdapter(TwitterApi twitterApi) {
        this.twitterApi = twitterApi;
    }

    @Override
    public Publicacao publicarConteudo(Conteudo conteudo) {
        try {
            if (!validarConteudo(conteudo)) {
                Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro("Conteúdo inválido para Twitter");
                return publicacao;
            }

            String mensagem = conteudo.getTexto();
            if (conteudo.getHashtags() != null) {
                for (String hashtag : conteudo.getHashtags()) {
                    mensagem += " #" + hashtag;
                }
            }

            twitterApi.postarTweet(mensagem);
            
            Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.PUBLICADO);
            return publicacao;
            
        } catch (Exception e) {
            Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.FALHOU);
            publicacao.setMensagemErro("Erro ao publicar no Twitter: " + e.getMessage());
            return publicacao;
        }
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        try {            
            twitterApi.obterMetricasTweet(publicacaoId);
            
            Estatisticas stats = new Estatisticas(publicacaoId, PLATAFORMA);
            stats.setVisualizacoes((int)(Math.random() * 50000));
            stats.setCurtidas((int)(Math.random() * stats.getVisualizacoes() * 0.02));
            stats.setCompartilhamentos((int)(Math.random() * stats.getCurtidas() * 0.3));
            stats.setComentarios((int)(Math.random() * stats.getCurtidas() * 0.1));
            
            return stats;
        } catch (Exception e) {
            return new Estatisticas(publicacaoId, PLATAFORMA);
        }
    }

    @Override
    public boolean validarConteudo(Conteudo conteudo) {
        if (conteudo == null || conteudo.getTexto() == null) {
            return false;
        }
        
        String textoCompleto = conteudo.getTexto();
        if (conteudo.getHashtags() != null) {
            for (String hashtag : conteudo.getHashtags()) {
                textoCompleto += " #" + hashtag;
            }
        }
        
        return textoCompleto.length() <= 280;
    }

    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
}
