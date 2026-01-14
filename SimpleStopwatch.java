import javax.swing.*;
import java.awt.*;

public class SimpleStopwatch {
    private static long elapsed;
    private static boolean running;
    private static Timer timer;
    private static JLabel timeLabel;
    private static JButton startStopButton, resetButton;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350,200);
        frame.setLayout(new BorderLayout());

        timeLabel = new JLabel("00:00:00.000", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 36));
        frame.add(timeLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        startStopButton = new JButton("Start");
        resetButton = new JButton("Reset");
        buttonPanel.add(startStopButton);
        buttonPanel.add(resetButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);
 
        // Timer setup
        timer = new Timer(10, e -> {
            if (running) {
                elapsed += 10; // Add 10 milliseconds per tick
            }
            updateTime();
        });

        // Start/Stop
        startStopButton.addActionListener(e -> {
            if (!running) {
                // Start or resume
                timer.start();
                running = true;
                startStopButton.setText("Stop");
            } else {
                // Pause
                timer.stop();
                running = false;
                startStopButton.setText("Start");
            }
        });

        // Reset
        resetButton.addActionListener(e -> {
            timer.stop();
            running = false;
            elapsed = 0;
            timeLabel.setText("00:00:00.000");
            startStopButton.setText("Start");
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void updateTime() {
        long hours = (elapsed / (1000 * 60 * 60)) % 24;
        long minutes = (elapsed / (1000 * 60)) % 60;
        long seconds = (elapsed / 1000) % 60;
        long millis = elapsed % 1000;

        timeLabel.setText(String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, millis));
    }
}