import java.net.http.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String token = System.getenv("DROPBOX_TOKEN");
        if (token == null || token.isBlank()) {
            System.err.println("Set env var DROPBOX_TOKEN to your access token");
            return;
        }

        String url = "https://api.dropboxapi.com/2/team/members/list_v2";
        String body = "{\"limit\":100}";

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        try{
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.println("Status: " + res.statusCode());
            System.out.println(res.body());
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}