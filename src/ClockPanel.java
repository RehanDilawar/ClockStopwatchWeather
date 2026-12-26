import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockPanel extends JPanel {
    public ClockPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 28, 36));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " LIVE DIGITAL CLOCK ", 0, 0,
                new Font("SansSerif", Font.BOLD, 12), Color.LIGHT_GRAY
        ));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JLabel clockLabel = new JLabel("", SwingConstants.CENTER);
        clockLabel.setFont(new Font("Monospaced", Font.BOLD, 38));
        clockLabel.setForeground(new Color(0, 230, 118));

        JLabel dateLabel = new JLabel("", SwingConstants.CENTER);
        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        add(clockLabel, BorderLayout.CENTER);
        add(dateLabel, BorderLayout.SOUTH);

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm:ss a");
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy");
        clockLabel.setText(LocalTime.now().format(timeFormat));
        dateLabel.setText(LocalDate.now().format(dateFormat));

        new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clockLabel.setText(LocalTime.now().format(timeFormat));
                dateLabel.setText(LocalDate.now().format(dateFormat));
            }
        }).start();
    }
}
