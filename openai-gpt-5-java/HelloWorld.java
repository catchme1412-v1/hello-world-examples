import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {
  public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
    String key = System.getenv("OPENAI_API_KEY");
    String jsonPayload = """
        {
          "model": "gpt-5-nano",
          "input": "what exactly is AI? Give me the answer like a one-liner that’ll make me laugh"
        }
      """;
    HttpRequest request = HttpRequest.newBuilder()
        .header("Authorization", "Bearer " + key)
        .header("Content-Type", "application/json")
        .timeout(Duration.ofSeconds(10))
        .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
        .version(HttpClient.Version.HTTP_2)
        .uri(new URI("https://api.openai.com/v1/responses")).build();
    HttpClient client = HttpClient.newBuilder()
        .build();
    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    System.out.println(response.statusCode());
    System.out.println(response.body());
  }
}