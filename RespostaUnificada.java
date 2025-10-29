import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;

public class RespostaUnificada {
    private boolean sucesso;
    private String mensagem;
    private String publicacaoId;
    private String plataforma;
    private LocalDateTime timestamp;
    private Map<String, Object> dadosAdicionais;
    private CodigoResposta codigo;

    public RespostaUnificada(boolean sucesso, String mensagem, String publicacaoId, String plataforma) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.publicacaoId = publicacaoId;
        this.plataforma = plataforma;
        this.timestamp = LocalDateTime.now();
        this.dadosAdicionais = new HashMap<>();
        this.codigo = sucesso ? CodigoResposta.SUCESSO : CodigoResposta.ERRO_GERAL;
    }

    public static RespostaUnificada sucesso(String publicacaoId, String plataforma, String mensagem) {
        return new RespostaUnificada(true, mensagem, publicacaoId, plataforma);
    }

    public static RespostaUnificada erro(String plataforma, String mensagem, CodigoResposta codigo) {
        RespostaUnificada resposta = new RespostaUnificada(false, mensagem, null, plataforma);
        resposta.codigo = codigo;
        return resposta;
    }

    public static RespostaUnificada dePublicacao(Publicacao publicacao) {
        boolean sucesso = publicacao.getStatus() == StatusPublicacao.PUBLICADO;
        String mensagem = sucesso ? "Publicação realizada com sucesso" : 
                         publicacao.getMensagemErro() != null ? publicacao.getMensagemErro() : "Falha na publicação";
        
        RespostaUnificada resposta = new RespostaUnificada(sucesso, mensagem, 
                                                          publicacao.getId(), publicacao.getPlataforma());
        
        resposta.adicionarDado("status", publicacao.getStatus());
        resposta.adicionarDado("dataPublicacao", publicacao.getDataPublicacao());
        resposta.adicionarDado("conteudoId", publicacao.getConteudo().getId());
        
        return resposta;
    }

    public void adicionarDado(String chave, Object valor) {
        dadosAdicionais.put(chave, valor);
    }

    public Object obterDado(String chave) {
        return dadosAdicionais.get(chave);
    }

    // Getters e Setters
    public boolean isSucesso() { return sucesso; }
    public void setSucesso(boolean sucesso) { this.sucesso = sucesso; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public String getPublicacaoId() { return publicacaoId; }
    public void setPublicacaoId(String publicacaoId) { this.publicacaoId = publicacaoId; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Map<String, Object> getDadosAdicionais() { return new HashMap<>(dadosAdicionais); }

    public CodigoResposta getCodigo() { return codigo; }
    public void setCodigo(CodigoResposta codigo) { this.codigo = codigo; }

    @Override
    public String toString() {
        return String.format("RespostaUnificada{sucesso=%s, plataforma='%s', mensagem='%s', id='%s', codigo=%s}", 
                           sucesso, plataforma, mensagem, publicacaoId, codigo);
    }

    public enum CodigoResposta {
        SUCESSO(200, "Operação realizada com sucesso"),
        ERRO_VALIDACAO(400, "Erro de validação de conteúdo"),
        ERRO_AUTENTICACAO(401, "Erro de autenticação na plataforma"),
        ERRO_LIMITE(429, "Limite de requisições excedido"),
        ERRO_PLATAFORMA(503, "Serviço da plataforma indisponível"),
        ERRO_GERAL(500, "Erro interno do sistema");

        private final int codigo;
        private final String descricao;

        CodigoResposta(int codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }

        public int getCodigo() { return codigo; }
        public String getDescricao() { return descricao; }
    }
}