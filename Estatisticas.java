public class Estatisticas {
    private String publicacaoId;
    private String plataforma;
    private int visualizacoes;
    private int curtidas;
    private int compartilhamentos;
    private int comentarios;
    private double engajamento;

    public Estatisticas(String publicacaoId, String plataforma) {
        this.publicacaoId = publicacaoId;
        this.plataforma = plataforma;
        this.visualizacoes = 0;
        this.curtidas = 0;
        this.compartilhamentos = 0;
        this.comentarios = 0;
        this.engajamento = 0.0;
    }

    public void calcularEngajamento() {
        if (visualizacoes > 0) {
            this.engajamento = ((double)(curtidas + compartilhamentos + comentarios) / visualizacoes) * 100;
        }
    }

    public String getPublicacaoId() { return publicacaoId; }
    public void setPublicacaoId(String publicacaoId) { this.publicacaoId = publicacaoId; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public int getVisualizacoes() { return visualizacoes; }
    public void setVisualizacoes(int visualizacoes) { 
        this.visualizacoes = visualizacoes;
        calcularEngajamento();
    }

    public int getCurtidas() { return curtidas; }
    public void setCurtidas(int curtidas) { 
        this.curtidas = curtidas;
        calcularEngajamento();
    }

    public int getCompartilhamentos() { return compartilhamentos; }
    public void setCompartilhamentos(int compartilhamentos) { 
        this.compartilhamentos = compartilhamentos;
        calcularEngajamento();
    }

    public int getComentarios() { return comentarios; }
    public void setComentarios(int comentarios) { 
        this.comentarios = comentarios;
        calcularEngajamento();
    }

    public double getEngajamento() { return engajamento; }

    @Override
    public String toString() {
        return String.format("Estatísticas [%s] - Visualizações: %d, Curtidas: %d, Compartilhamentos: %d, Comentários: %d, Engajamento: %.2f%%",
                plataforma, visualizacoes, curtidas, compartilhamentos, comentarios, engajamento);
    }
}