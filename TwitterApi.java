public class TwitterApi {
    public String postarTweet(String mensagem) {
        System.out.println("Tweet postado no Twitter: " + mensagem);
        return "TW_" + System.currentTimeMillis();
    }

    public String obterMetricasTweet(String tweetId) {
        System.out.println("Obtendo métricas do tweet: " + tweetId);
        return "Métricas do tweet: " + tweetId + " - Views: " + (int)(Math.random() * 10000);
    }

    public boolean deletarTweet(String tweetId) {
        System.out.println("Tweet " + tweetId + " deletado");
        return true;
    }
}

