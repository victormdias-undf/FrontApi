import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class request {
    public String enviarDados(String nome, String email) throws IOException {
        String urlString = "http://127.0.0.1:8080/dados";
        String params = "name=" + URLEncoder.encode(nome, "UTF-8")
                + "&email=" + URLEncoder.encode(email, "UTF-8");
        byte[] postData = params.getBytes(StandardCharsets.UTF_8);

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        conn.setRequestProperty("Content-Length", String.valueOf(postData.length));
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(postData);
        }

        int status = conn.getResponseCode();
        InputStream responseStream = status < HttpURLConnection.HTTP_BAD_REQUEST
                ? conn.getInputStream()
                : conn.getErrorStream();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(responseStream, StandardCharsets.UTF_8))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line).append("\n");
            }
            return "HTTP " + status + "\n" + response.toString().trim();
        } finally {
            conn.disconnect();
        }
    }
}
