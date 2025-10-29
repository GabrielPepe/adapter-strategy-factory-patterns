import java.util.HashMap;
import java.util.Map;

public class ConfiguracaoAmbiente {
    public enum Ambiente {
        DESENVOLVIMENTO,
        HOMOLOGACAO,
        PRODUCAO
    }

    private static Ambiente ambienteAtual = Ambiente.DESENVOLVIMENTO;
    private static Map<Ambiente, ConfiguracaoPlataforma> configuracoes = new HashMap<>();

    static {
        ConfiguracaoPlataforma dev = new ConfiguracaoPlataforma();
        dev.setTwitterHabilitado(true);
        dev.setInstagramHabilitado(true);
        dev.setLinkedinHabilitado(true);
        dev.setTiktokHabilitado(true);
        dev.setLogDetalhado(true);
        configuracoes.put(Ambiente.DESENVOLVIMENTO, dev);

        ConfiguracaoPlataforma hml = new ConfiguracaoPlataforma();
        hml.setTwitterHabilitado(true);
        hml.setInstagramHabilitado(true);
        hml.setLinkedinHabilitado(true);
        hml.setTiktokHabilitado(true);
        hml.setLogDetalhado(true);
        configuracoes.put(Ambiente.HOMOLOGACAO, hml);

        ConfiguracaoPlataforma prod = new ConfiguracaoPlataforma();
        prod.setTwitterHabilitado(true);
        prod.setInstagramHabilitado(true);
        prod.setLinkedinHabilitado(true);
        prod.setTiktokHabilitado(true);
        prod.setLogDetalhado(false);
        configuracoes.put(Ambiente.PRODUCAO, prod);
    }

    public static void definirAmbiente(Ambiente ambiente) {
        ambienteAtual = ambiente;
        System.out.println("Ambiente configurado para: " + ambiente);
    }

    public static Ambiente getAmbienteAtual() {
        return ambienteAtual;
    }

    public static ConfiguracaoPlataforma getConfiguracao() {
        return configuracoes.get(ambienteAtual);
    }

    public static boolean isPlataformaHabilitada(TipoPlataforma plataforma) {
        ConfiguracaoPlataforma config = getConfiguracao();
        
        switch (plataforma) {
            case TWITTER:
                return config.isTwitterHabilitado();
            case INSTAGRAM:
                return config.isInstagramHabilitado();
            case LINKEDIN:
                return config.isLinkedinHabilitado();
            case TIKTOK:
                return config.isTiktokHabilitado();
            default:
                return false;
        }
    }

    public static boolean isLogDetalhadoHabilitado() {
        return getConfiguracao().isLogDetalhado();
    }

    public static class ConfiguracaoPlataforma {
        private boolean twitterHabilitado;
        private boolean instagramHabilitado;
        private boolean linkedinHabilitado;
        private boolean tiktokHabilitado;
        private boolean logDetalhado;

        public boolean isTwitterHabilitado() { return twitterHabilitado; }
        public void setTwitterHabilitado(boolean twitterHabilitado) { this.twitterHabilitado = twitterHabilitado; }

        public boolean isInstagramHabilitado() { return instagramHabilitado; }
        public void setInstagramHabilitado(boolean instagramHabilitado) { this.instagramHabilitado = instagramHabilitado; }

        public boolean isLinkedinHabilitado() { return linkedinHabilitado; }
        public void setLinkedinHabilitado(boolean linkedinHabilitado) { this.linkedinHabilitado = linkedinHabilitado; }

        public boolean isTiktokHabilitado() { return tiktokHabilitado; }
        public void setTiktokHabilitado(boolean tiktokHabilitado) { this.tiktokHabilitado = tiktokHabilitado; }

        public boolean isLogDetalhado() { return logDetalhado; }
        public void setLogDetalhado(boolean logDetalhado) { this.logDetalhado = logDetalhado; }
    }
}