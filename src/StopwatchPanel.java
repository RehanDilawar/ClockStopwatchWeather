import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StopwatchPanel extends JPanel {
    public StopwatchPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(33, 37, 48));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " STOPWATCH ", 0, 0,
                new Font("SansSerif", Font.BOLD, 12), Color.LIGHT_GRAY
        ));

        JLabel stopwatchLabel = new JLabel("00:00:00.0", SwingConstants.CENTER);
        stopwatchLabel.setFont(new Font("Monospaced", Font.BOLD, 34));
        stopwatchLabel.setForeground(new Color(64, 196, 255));
        stopwatchLabel.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        buttonPanel.setBackground(new Color(33, 37, 48));

        JButton startBtn = new JButton("Start");
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        startBtn.setBackground(new Color(46, 125, 50));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFocusPainted(false);
        startBtn.setPreferredSize(new Dimension(80, 30));

        JButton stopBtn = new JButton("Stop");
        stopBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        stopBtn.setBackground(new Color(198, 40, 40));
        stopBtn.setForeground(Color.WHITE);
        stopBtn.setFocusPainted(false);
        stopBtn.setPreferredSize(new Dimension(80, 30));
        stopBtn.setEnabled(false);

        JButton lapBtn = new JButton("Lap");
        lapBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        lapBtn.setBackground(new Color(239, 108, 0));
        lapBtn.setForeground(Color.WHITE);
        lapBtn.setFocusPainted(false);
        lapBtn.setPreferredSize(new Dimension(80, 30));
        lapBtn.setEnabled(false);

        JButton resetBtn = new JButton("Reset");
        resetBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        resetBtn.setBackground(new Color(84, 110, 122));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.setPreferredSize(new Dimension(80, 30));

        buttonPanel.add(startBtn);
        buttonPanel.add(stopBtn);
        buttonPanel.add(lapBtn);
        buttonPanel.add(resetBtn);

        DefaultListModel<String> lapListModel = new DefaultListModel<>();
        JList<String> lapList = new JList<>(lapListModel);
        lapList.setBackground(new Color(24, 27, 35));
        lapList.setForeground(new Color(220, 230, 240));
        lapList.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane lapScrollPane = new JScrollPane(lapList);
        lapScrollPane.setPreferredSize(new Dimension(400, 110));
        lapScrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 80, 95)),
                " Laps ", 0, 0,
                new Font("SansSerif", Font.PLAIN, 11), Color.LIGHT_GRAY
        ));
        lapScrollPane.getViewport().setBackground(new Color(24, 27, 35));

        JPanel stopwatchTop = new JPanel(new BorderLayout());
        stopwatchTop.setBackground(new Color(33, 37, 48));
        stopwatchTop.add(stopwatchLabel, BorderLayout.CENTER);
        stopwatchTop.add(buttonPanel, BorderLayout.SOUTH);

        add(stopwatchTop, BorderLayout.NORTH);
        add(lapScrollPane, BorderLayout.CENTER);

        int[] state = {0, 0, 0, 0};
        Timer stopwatchTimer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                state[0] += 100;
                int h = state[0] / 3600000;
                int m = (state[0] / 60000) % 60;
                int s = (state[0] / 1000) % 60;
                int d = (state[0] / 100) % 10;
                stopwatchLabel.setText(String.format("%02d:%02d:%02d.%d", h, m, s, d));
            }
        });

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (state[3] == 0) {
                    stopwatchTimer.start();
                    state[3] = 1;
                    startBtn.setEnabled(false);
                    stopBtn.setEnabled(true);
                    lapBtn.setEnabled(true);
                }
            }
        });

        stopBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (state[3] == 1) {
                    stopwatchTimer.stop();
                    state[3] = 0;
                    startBtn.setEnabled(true);
                    stopBtn.setEnabled(false);
                    lapBtn.setEnabled(false);
                }
            }
        });

        lapBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                state[2]++;
                int split = state[0] - state[1];
                state[1] = state[0];
                String splitStr = String.format("%02d:%02d:%02d.%d",
                        split / 3600000, (split / 60000) % 60, (split / 1000) % 60, (split / 100) % 10);
                String totalStr = String.format("%02d:%02d:%02d.%d",
                        state[0] / 3600000, (state[0] / 60000) % 60, (state[0] / 1000) % 60, (state[0] / 100) % 10);
                lapListModel.add(0, String.format("Lap %02d  |  Split: %s  |  Total: %s", state[2], splitStr, totalStr));
            }
        });

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopwatchTimer.stop();
                state[0] = 0;
                state[1] = 0;
                state[2] = 0;
                state[3] = 0;
                stopwatchLabel.setText("00:00:00.0");
                lapListModel.clear();
                startBtn.setEnabled(true);
                stopBtn.setEnabled(false);
                lapBtn.setEnabled(false);
            }
        });
    }
}
