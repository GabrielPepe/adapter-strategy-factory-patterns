public interface ISocialMediaAdapter {
    Publicacao publicarConteudo(Conteudo conteudo);
    Estatisticas obterEstatisticas(String publicacaoId);
    boolean validarConteudo(Conteudo conteudo);
    String getNomePlataforma();
}