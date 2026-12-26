import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

public class WeatherPanel extends JPanel {
    public WeatherPanel() {
        Map<String, double[]> cityCoords = new LinkedHashMap<>();
        cityCoords.put("Karachi", new double[]{24.8607, 67.0011});
        cityCoords.put("Multan", new double[]{30.1575, 71.5249});
        cityCoords.put("Islamabad", new double[]{33.6844, 73.0479});
        cityCoords.put("Lahore", new double[]{31.5497, 74.3436});
        cityCoords.put("Peshawar", new double[]{34.0151, 71.5249});
        cityCoords.put("Hyderabad", new double[]{25.3960, 68.3578});
        cityCoords.put("Skardu", new double[]{35.2971, 75.6333});
        cityCoords.put("Muzaffarabad", new double[]{34.3700, 73.4711});
        cityCoords.put("Quetta", new double[]{30.1798, 66.9750});

        setLayout(new BorderLayout());
        setBackground(new Color(30, 40, 50));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " LIVE WEATHER (OPEN-METEO) ", 0, 0,
                new Font("SansSerif", Font.BOLD, 12), Color.LIGHT_GRAY
        ));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JPanel topWeatherBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        topWeatherBar.setBackground(new Color(30, 40, 50));

        JComboBox<String> cityDropdown = new JComboBox<>(cityCoords.keySet().toArray(new String[0]));
        cityDropdown.setSelectedItem("Multan");
        cityDropdown.setFont(new Font("SansSerif", Font.BOLD, 13));

        JButton refreshWeatherBtn = new JButton("Check");
        refreshWeatherBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        refreshWeatherBtn.setBackground(new Color(2, 136, 209));
        refreshWeatherBtn.setForeground(Color.WHITE);
        refreshWeatherBtn.setFocusPainted(false);
        refreshWeatherBtn.setPreferredSize(new Dimension(80, 28));

        topWeatherBar.add(cityDropdown);
        topWeatherBar.add(refreshWeatherBtn);

        JLabel tempLabel = new JLabel("-- °C", SwingConstants.CENTER);
        tempLabel.setFont(new Font("Monospaced", Font.BOLD, 34));
        tempLabel.setForeground(new Color(255, 193, 7));

        JLabel conditionLabel = new JLabel("Select a city to load weather", SwingConstants.CENTER);
        conditionLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        conditionLabel.setForeground(Color.LIGHT_GRAY);
        conditionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        add(topWeatherBar, BorderLayout.NORTH);
        add(tempLabel, BorderLayout.CENTER);
        add(conditionLabel, BorderLayout.SOUTH);

        Runnable fetchWeather = new Runnable() {
            @Override
            public void run() {
                String city = (String) cityDropdown.getSelectedItem();
                if (city == null) return;
                double[] coords = cityCoords.get(city);
                conditionLabel.setText("Loading " + city + "...");

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            WeatherService.WeatherResult result =
                                    WeatherService.fetch(coords[0], coords[1]);

                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    if (result.getTemperature() != null) {
                                        tempLabel.setText(result.getTemperature() + " °C");
                                        conditionLabel.setText(city + " • " + result.getCondition());
                                    } else {
                                        tempLabel.setText("-- °C");
                                        conditionLabel.setText("Could not parse weather data");
                                    }
                                }
                            });
                        } catch (Exception ex) {
                            SwingUtilities.invokeLater(new Runnable() {
                                @Override
                                public void run() {
                                    tempLabel.setText("-- °C");
                                    conditionLabel.setText("Network error (check internet)");
                                }
                            });
                        }
                    }
                }).start();
            }
        };

        cityDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchWeather.run();
            }
        });

        refreshWeatherBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchWeather.run();
            }
        });

        fetchWeather.run();
    }
}
