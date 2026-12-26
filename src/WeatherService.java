import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WeatherService {
    public static WeatherResult fetch(double latitude, double longitude) throws Exception {
        String urlStr = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%.4f&longitude=%.4f&current=temperature_2m,weather_code",
                latitude, longitude
        );
        HttpURLConnection conn = (HttpURLConnection) URI.create(urlStr).toURL().openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        String json = response.toString();
        int currentIdx = json.indexOf("\"current\":");
        String currentSection = currentIdx != -1 ? json.substring(currentIdx) : "";

        Matcher tempMatcher = Pattern.compile("\"temperature_2m\"\\s*:\\s*(-?\\d+\\.?\\d*)").matcher(currentSection);
        String temperature = tempMatcher.find() ? tempMatcher.group(1) : null;

        Matcher codeMatcher = Pattern.compile("\"weather_code\"\\s*:\\s*(\\d+)").matcher(currentSection);
        int code = codeMatcher.find() ? Integer.parseInt(codeMatcher.group(1)) : -1;

        String condition = "Unknown";
        if (code == 0) condition = "Clear Sky";
        else if (code <= 3) condition = "Partly Cloudy";
        else if (code == 45 || code == 48) condition = "Foggy";
        else if (code >= 51 && code <= 67) condition = "Rain / Drizzle";
        else if (code >= 71 && code <= 77) condition = "Snowfall";
        else if (code >= 80 && code <= 82) condition = "Rain Showers";
        else if (code >= 95) condition = "Thunderstorm";

        return new WeatherResult(temperature, condition);
    }

    public static class WeatherResult {
        private final String temperature;
        private final String condition;

        public WeatherResult(String temperature, String condition) {
            this.temperature = temperature;
            this.condition = condition;
        }

        public String getTemperature() {
            return temperature;
        }

        public String getCondition() {
            return condition;
        }
    }
}
