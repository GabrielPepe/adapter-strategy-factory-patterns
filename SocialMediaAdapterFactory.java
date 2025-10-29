import java.util.HashMap;
import java.util.Map;

// Factory Method Pattern
public class SocialMediaAdapterFactory {
    private static final Map<TipoPlataforma, ISocialMediaAdapter> adapters = new HashMap<>();
    
    static {
        TwitterApi twitterApi = new TwitterApi();
        InstagramApi instagramApi = new InstagramApi();
        LinkedInApi linkedInApi = new LinkedInApi();
        TikTokApi tikTokApi = new TikTokApi();
        
        adapters.put(TipoPlataforma.TWITTER, new TwitterAdapter(twitterApi));
        adapters.put(TipoPlataforma.INSTAGRAM, new InstagramAdapter(instagramApi));
        adapters.put(TipoPlataforma.LINKEDIN, new LinkedInAdapter(linkedInApi));
        adapters.put(TipoPlataforma.TIKTOK, new TikTokAdapter(tikTokApi));
    }

    // Factory Method
    public static ISocialMediaAdapter criarAdapter(TipoPlataforma tipo) {
        if (!ConfiguracaoAmbiente.isPlataformaHabilitada(tipo)) {
            throw new IllegalStateException("Plataforma " + tipo + " não habilitada no ambiente " + 
                                          ConfiguracaoAmbiente.getAmbienteAtual());
        }
        
        ISocialMediaAdapter adapter = adapters.get(tipo);
        if (adapter == null) {
            throw new IllegalArgumentException("Adapter não disponível para: " + tipo);
        }
        return adapter;
    }

    public static ISocialMediaAdapter criarAdapter(String nomePlataforma) {
        TipoPlataforma tipo = TipoPlataforma.fromString(nomePlataforma);
        return criarAdapter(tipo);
    }

    public static void configurarAdapter(TipoPlataforma tipo, ISocialMediaAdapter adapter) {
        adapters.put(tipo, adapter);
    }

    public static TipoPlataforma[] getPlataformasDisponiveis() {
        return adapters.keySet().toArray(new TipoPlataforma[0]);
    }

    public static boolean isPlataformaDisponivel(TipoPlataforma tipo) {
        return adapters.containsKey(tipo);
    }
}