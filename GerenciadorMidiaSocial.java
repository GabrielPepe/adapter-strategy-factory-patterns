import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class GerenciadorMidiaSocial {
    private ISocialMediaAdapter estrategiaAtual;
    private Map<String, Publicacao> publicacoes;
    private List<ISocialMediaAdapter> plataformasAtivas;

    public GerenciadorMidiaSocial() {
        this.publicacoes = new HashMap<>();
        this.plataformasAtivas = new ArrayList<>();
    }

        // Strategy Pattern
    public void definirEstrategia(ISocialMediaAdapter adapter) {
        this.estrategiaAtual = adapter;
    }

    public void definirEstrategia(TipoPlataforma tipo) {
        this.estrategiaAtual = SocialMediaAdapterFactory.criarAdapter(tipo);
    }

    public void definirEstrategia(String nomePlataforma) {
        this.estrategiaAtual = SocialMediaAdapterFactory.criarAdapter(nomePlataforma);
    }

    public void adicionarPlataforma(TipoPlataforma tipo) {
        ISocialMediaAdapter adapter = SocialMediaAdapterFactory.criarAdapter(tipo);
        if (!plataformasAtivas.contains(adapter)) {
            plataformasAtivas.add(adapter);
        }
    }

    public Publicacao publicarConteudo(Conteudo conteudo) {
        if (estrategiaAtual == null) {
            throw new IllegalStateException("Nenhuma estratégia de plataforma definida");
        }

        Publicacao publicacao = estrategiaAtual.publicarConteudo(conteudo);
        publicacoes.put(publicacao.getId(), publicacao);
        
        System.out.println("=== RESULTADO DA PUBLICAÇÃO ===");
        System.out.println("Plataforma: " + publicacao.getPlataforma());
        System.out.println("Status: " + publicacao.getStatus());
        if (publicacao.getMensagemErro() != null) {
            System.out.println("Erro: " + publicacao.getMensagemErro());
        }
        System.out.println("================================");
        
        return publicacao;
    }

    public List<Publicacao> publicarEmTodasPlataformas(Conteudo conteudo) {
        List<Publicacao> resultados = new ArrayList<>();
        
        System.out.println("=== PUBLICAÇÃO MULTIPLATAFORMA ===");
        System.out.println("Conteúdo: " + conteudo.getTexto());
        System.out.println("===================================");
        
        for (ISocialMediaAdapter adapter : plataformasAtivas) {
            if (adapter.validarConteudo(conteudo)) {
                try {
                    Publicacao publicacao = adapter.publicarConteudo(conteudo);
                    publicacoes.put(publicacao.getId(), publicacao);
                    resultados.add(publicacao);
                    
                    System.out.println("✓ " + adapter.getNomePlataforma() + ": " + publicacao.getStatus());
                } catch (Exception e) {
                    System.out.println("✗ " + adapter.getNomePlataforma() + ": ERRO - " + e.getMessage());
                }
            } else {
                System.out.println("⚠ " + adapter.getNomePlataforma() + ": Conteúdo inválido para esta plataforma");
            }
        }
        
        System.out.println("===================================");
        return resultados;
    }

    public Estatisticas obterEstatisticas(String publicacaoId) {
        if (estrategiaAtual == null) {
            throw new IllegalStateException("Nenhuma estratégia de plataforma definida");
        }

        return estrategiaAtual.obterEstatisticas(publicacaoId);
    }

    public void gerarRelatorioEstatisticas() {
        System.out.println("\n=== RELATÓRIO DE ESTATÍSTICAS ===");
        
        for (Map.Entry<String, Publicacao> entry : publicacoes.entrySet()) {
            Publicacao pub = entry.getValue();
            
            if (pub.getStatus() == StatusPublicacao.PUBLICADO) {
                // Encontra o adapter apropriado
                ISocialMediaAdapter adapter = null;
                for (ISocialMediaAdapter a : plataformasAtivas) {
                    if (a.getNomePlataforma().equals(pub.getPlataforma())) {
                        adapter = a;
                        break;
                    }
                }
                
                if (adapter != null) {
                    Estatisticas stats = adapter.obterEstatisticas(pub.getId());
                    System.out.println(stats.toString());
                }
            }
        }
        System.out.println("==================================");
    }

    public boolean validarConteudo(Conteudo conteudo) {
        if (estrategiaAtual == null) {
            throw new IllegalStateException("Nenhuma estratégia de plataforma definida");
        }
        
        return estrategiaAtual.validarConteudo(conteudo);
    }

    public ISocialMediaAdapter getEstrategiaAtual() {
        return estrategiaAtual;
    }

    public List<ISocialMediaAdapter> getPlataformasAtivas() {
        return new ArrayList<>(plataformasAtivas);
    }

    public Map<String, Publicacao> getPublicacoes() {
        return new HashMap<>(publicacoes);
    }

    public void listarPlataformasDisponiveis() {
        System.out.println("\n=== PLATAFORMAS DISPONÍVEIS ===");
        for (TipoPlataforma tipo : SocialMediaAdapterFactory.getPlataformasDisponiveis()) {
            System.out.println("- " + tipo.getNome());
        }
        System.out.println("===============================");
    }
}