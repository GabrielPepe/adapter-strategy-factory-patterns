public class Conteudo {
    private String id;
    private String texto;
    private String imagem;
    private String video;
    private String[] hashtags;
    private TipoConteudo tipo;

    public Conteudo(String id, String texto) {
        this.id = id;
        this.texto = texto;
        this.tipo = TipoConteudo.TEXTO;
    }

    public Conteudo(String id, String texto, String imagem) {
        this.id = id;
        this.texto = texto;
        this.imagem = imagem;
        this.tipo = TipoConteudo.IMAGEM;
    }

    public Conteudo(String id, String texto, String[] hashtags) {
        this.id = id;
        this.texto = texto;
        this.hashtags = hashtags;
        this.tipo = TipoConteudo.TEXTO;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    public String getVideo() { return video; }
    public void setVideo(String video) { this.video = video; }

    public String[] getHashtags() { return hashtags; }
    public void setHashtags(String[] hashtags) { this.hashtags = hashtags; }

    public TipoConteudo getTipo() { return tipo; }
    public void setTipo(TipoConteudo tipo) { this.tipo = tipo; }
}