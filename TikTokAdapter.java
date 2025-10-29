// Adapter Pattern - adapta TikTokApi para ISocialMediaAdapter
public class TikTokAdapter implements ISocialMediaAdapter {
    private TikTokApi tikTokApi;
    private static final String PLATAFORMA = "TikTok";

    public TikTokAdapter(TikTokApi tikTokApi) {
        this.tikTokApi = tikTokApi;
    }

    @Override
    public Publicacao publicarConteudo(Conteudo conteudo) {
        try {
            if (!validarConteudo(conteudo)) {
                Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro("Conteúdo inválido para TikTok");
                return publicacao;
            }

            TikTokApi.TikTokUploadResult result = tikTokApi.uploadVideo(
                conteudo.getVideo(), 
                conteudo.getTexto(), 
                conteudo.getHashtags()
            );
            
            Publicacao publicacao = new Publicacao(result.videoId, PLATAFORMA, conteudo);
            
            if ("PROCESSING".equals(result.uploadStatus)) {
                publicacao.setStatus(StatusPublicacao.AGENDADO);
            } else if ("SUCCESS".equals(result.uploadStatus)) {
                publicacao.setStatus(StatusPublicacao.PUBLICADO);
            } else {
                publicacao.setStatus(StatusPublicacao.FALHOU);
                publicacao.setMensagemErro("Falha no upload do vídeo");
            }
            
            return publicacao;
            
        } catch (Exception e) {
            Publicacao publicacao = new Publicacao(conteudo.getId(), PLATAFORMA, conteudo);
            publicacao.setStatus(StatusPublicacao.FALHOU);
            publicacao.setMensagemErro("Erro ao publicar no TikTok: " + e.getMessage());
            return publicacao;
        }
    }

    @Override
    public Estatisticas obterEstatisticas(String publicacaoId) {
        try {
            TikTokApi.TikTokVideoStats stats = tikTokApi.getVideoStatistics(publicacaoId);
            
            Estatisticas estatisticas = new Estatisticas(publicacaoId, PLATAFORMA);
            estatisticas.setVisualizacoes(stats.views);
            estatisticas.setCurtidas(stats.likes);
            estatisticas.setCompartilhamentos(stats.shares);
            estatisticas.setComentarios(stats.comments);
            
            return estatisticas;
        } catch (Exception e) {
            return new Estatisticas(publicacaoId, PLATAFORMA);
        }
    }

    @Override
    public boolean validarConteudo(Conteudo conteudo) {
        if (conteudo == null) {
            return false;
        }
        
        if (conteudo.getTipo() != TipoConteudo.VIDEO || conteudo.getVideo() == null) {
            return false;
        }
        
        if (conteudo.getTexto() != null && conteudo.getTexto().length() > 300) {
            return false;
        }
        if (conteudo.getHashtags() != null && conteudo.getHashtags().length > 10) {
            return false;
        }
        
        return true;
    }

    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
}