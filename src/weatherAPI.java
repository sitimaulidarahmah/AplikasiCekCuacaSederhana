import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;

public class weatherAPI {
    private static final String API_KEY = "8c48a5c820b795d4889ca31fc185a0f3";

    public static weatherData getWeather(String city) {
        try {
            // Encode nama kota agar URL valid
            String cityEncoded = URLEncoder.encode(city, "UTF-8");

            String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                                + cityEncoded + "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject obj = new JSONObject(response.toString());

            String kondisi = obj.getJSONArray("weather").getJSONObject(0).getString("main");
            double suhu = obj.getJSONObject("main").getDouble("temp");
            int kelembapan = obj.getJSONObject("main").getInt("humidity");
            double angin = obj.getJSONObject("wind").getDouble("speed");

            return new weatherData(city, kondisi, suhu, kelembapan, angin);

        } catch (Exception e) {
            System.out.println("Error API: " + e.getMessage());
            return null;
        }
    }
}
