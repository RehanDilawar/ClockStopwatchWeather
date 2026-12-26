import javax.swing.*;
import java.awt.*;

public class ClockStopwatchWeather extends JFrame {

    public ClockStopwatchWeather() {
        setTitle("Digital Clock, Stopwatch & Weather");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        add(new ClockPanel());
        add(Box.createVerticalStrut(6));
        add(new StopwatchPanel());
        add(Box.createVerticalStrut(6));
        add(new WeatherPanel());

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ClockStopwatchWeather();
            }
        });
    }
}