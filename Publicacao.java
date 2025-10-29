import java.time.LocalDateTime;

public class Publicacao {
    private String id;
    private String plataforma;
    private Conteudo conteudo;
    private LocalDateTime dataPublicacao;
    private StatusPublicacao status;
    private String mensagemErro;

    public Publicacao(String id, String plataforma, Conteudo conteudo) {
        this.id = id;
        this.plataforma = plataforma;
        this.conteudo = conteudo;
        this.dataPublicacao = LocalDateTime.now();
        this.status = StatusPublicacao.PENDENTE;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public Conteudo getConteudo() { return conteudo; }
    public void setConteudo(Conteudo conteudo) { this.conteudo = conteudo; }

    public LocalDateTime getDataPublicacao() { return dataPublicacao; }
    public void setDataPublicacao(LocalDateTime dataPublicacao) { this.dataPublicacao = dataPublicacao; }

    public StatusPublicacao getStatus() { return status; }
    public void setStatus(StatusPublicacao status) { this.status = status; }

    public String getMensagemErro() { return mensagemErro; }
    public void setMensagemErro(String mensagemErro) { this.mensagemErro = mensagemErro; }
}