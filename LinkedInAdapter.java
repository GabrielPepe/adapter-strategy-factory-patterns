// Adapter Pattern - adapta LinkedInApi para ISocialMediaAdapter
public class LinkedInAdapter implements ISocialMediaAdapter {
    private LinkedInApi linkedInApi;
    private static final String PLATAFORMA = "LinkedIn";

    public LinkedInAdapter(LinkedInApi linkedInApi) {
        this.linkedInApi = linkedInApi;
    }

    @Override
    public Publicacao publicarConteudo(Conteudo conteudo) {
        try {
            if (!validarConteudo(conteudo)) {
                Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro("Conteúdo inválido para LinkedIn");
                return publicacao;
            }

            LinkedInApi.LinkedInResponse response;
            
            if (conteudo.getTexto().length() > 1300) {
                response = linkedInApi.publicarArtigo("Artigo", conteudo.getTexto());
            } else {
                response = linkedInApi.compartilharAtualizacao(conteudo.getTexto(), conteudo.getImagem());
            }
            
            Publicacao publicacao = new Publicacao(response.id, PLATAFORMA, conteudo);
            
            if ("SUCCESS".equals(response.status)) {
                publicacao.setStatus(StatusPublicacao.PUBLICADO);
            } else {
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro(response.message);
            }
            
            return publicacao;
            
        } catch (Exception e) {
            Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.FALHOU);
            publicacao.setMensagemErro("Erro ao publicar no LinkedIn: " + e.getMessage());
            return publicacao;
        }
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        try {
            LinkedInApi.LinkedInAnalytics analytics = linkedInApi.obterEstatisticasPost(publicacaoId);
            
            Estatisticas stats = new Estatisticas(publicacaoId, PLATAFORMA);
            stats.setVisualizacoes(analytics.visualizacoes);
            stats.setCurtidas(analytics.reacoes);
            stats.setCompartilhamentos(analytics.compartilhamentos);
            stats.setComentarios(analytics.comentarios);
            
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
        
        if (conteudo.getTexto().length() > 3000) {
            return false;
        }
        
        if (conteudo.getTipo() == TipoConteudo.VIDEO) {
            return false;
        }
        
        return true;
    }

    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
}