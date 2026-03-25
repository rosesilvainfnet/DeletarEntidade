import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class DeletarEntidade {

    public static void main(String[] args) {
        String urlApi = "https://apichallenges.eviltester.com/sim/entities/9";

        try {
            URL url = new URL(urlApi);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("DELETE");
            connection.setRequestProperty("Accept", "application/json");

            int status = connection.getResponseCode();
            System.out.println("Status do DELETE: " + status);

            // Algumas APIs não devolvem corpo no DELETE, então verificamos se há algo para ler
            if (status == 200 || status == 204) {
                System.out.println("Entidade 9 removida com sucesso (simulação).");
            }

            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
