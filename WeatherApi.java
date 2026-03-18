import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class WeatherApi {
    public static void main(String[] args) {
        try {
            // 1. 基础 URL
            String baseUrl = "https://api.open-meteo.com/v1/forecast";

            // 2. 参数（用新版 current 数组）
            String latitude = "45.5";
            String longitude = "-73.6";
            String currentParams = "temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code";

            // 3. 编码并拼接 URL
            String urlStr = baseUrl + "?" +
                    "latitude=" + latitude +
                    "&longitude=" + longitude +
                    "&current=" + URLEncoder.encode(currentParams, StandardCharsets.UTF_8) +
                    "&timezone=auto";

            // 4. 创建 HTTP 客户端
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlStr))
                    .build();

            // 5. 发送请求
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 6. 打印返回的 JSON
            System.out.println(response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
