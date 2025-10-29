public class InstagramApi {
    public String publicarPost(String texto, String imagemUrl) {
        System.out.println("Post publicado no Instagram: " + texto);
        if (imagemUrl != null) {
            System.out.println("Imagem anexada: " + imagemUrl);
        }
        return "IG_" + System.currentTimeMillis();
    }

    public String publicarStory(String conteudo, int duracaoSegundos) {
        System.out.println("Story publicado no Instagram: " + conteudo + " (duração: " + duracaoSegundos + "s)");
        return "STORY_" + System.currentTimeMillis();
    }

    public InstagramMetricas obterAnalytics(String postId) {
        InstagramMetricas metricas = new InstagramMetricas();
        metricas.alcance = (int)(Math.random() * 10000);
        metricas.impressoes = metricas.alcance + (int)(Math.random() * 5000);
        metricas.curtidas = (int)(Math.random() * metricas.alcance * 0.1);
        metricas.comentarios = (int)(Math.random() * metricas.curtidas * 0.05);
        metricas.salvamentos = (int)(Math.random() * metricas.curtidas * 0.02);
        return metricas;
    }

    public static class InstagramMetricas {
        public int alcance;
        public int impressoes;
        public int curtidas;
        public int comentarios;
        public int salvamentos;
    }
}