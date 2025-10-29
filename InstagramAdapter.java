// Adapter Pattern - adapta InstagramApi para ISocialMediaAdapter
public class InstagramAdapter implements ISocialMediaAdapter {
    private InstagramApi instagramApi;
    private static final String PLATAFORMA = "Instagram";

    public InstagramAdapter(InstagramApi instagramApi) {
        this.instagramApi = instagramApi;
    }

    @Override
    public Publicacao publicarConteudo(Conteudo conteudo) {
        try {
            if (!validarConteudo(conteudo)) {
                Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro("Conteúdo inválido para Instagram");
                return publicacao;
            }

            String publicacaoId;
            
            if (conteudo.getTipo() == TipoConteudo.STORY) {
                publicacaoId = instagramApi.publicarStory(conteudo.getTexto(), 24);
            } else {
                publicacaoId = instagramApi.publicarPost(conteudo.getTexto(), conteudo.getImagem());
            }
            
            Publicacao publicacao = new Publicacao(publicacaoId, PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.PUBLICADO);
            return publicacao;
            
        } catch (Exception e) {
            Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.FALHOU);
            publicacao.setMensagemErro("Erro ao publicar no Instagram: " + e.getMessage());
            return publicacao;
        }
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        try {
            InstagramApi.InstagramMetricas metricas = instagramApi.obterAnalytics(publicacaoId);
            
            Estatisticas stats = new Estatisticas(publicacaoId, PLATAFORMA);
            stats.setVisualizacoes(metricas.alcance);
            stats.setCurtidas(metricas.curtidas);
            stats.setCompartilhamentos(metricas.salvamentos);
            stats.setComentarios(metricas.comentarios);
            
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
        
        if (conteudo.getTexto().length() > 2200) {
            return false;
        }
        
        if (conteudo.getTipo() == TipoConteudo.IMAGEM && conteudo.getImagem() == null) {
            return false;
        }
        
        return true;
    }

    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
}