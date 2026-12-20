/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package studyplan;

import javax.swing.*;
import java.awt.*;

public class LoadingScreen extends JFrame {

    private JProgressBar progressBar;
    private JLabel loadingText;
    private Timer timer;
    private int progress = 0;

    public LoadingScreen() {
        setTitle("Study Plan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);

        // Setting background nya
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(57, 70, 195));
        mainPanel.setLayout(new GridBagLayout());

        // Container
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        // Icon
        JLabel icon = new JLabel("\u2713", SwingConstants.CENTER);

        icon.setFont(new Font("Segoe UI Symbol", Font.BOLD, 75));
        icon.setForeground(new Color(57, 70, 195));

        icon.setOpaque(true);
        icon.setBackground(Color.WHITE);

        icon.setPreferredSize(new Dimension(125, 115));
        icon.setMaximumSize(new Dimension(125, 115));

        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Judul
        JLabel title = new JLabel("Study Plan");
        title.setFont(new Font("Arial", Font.BOLD, 64));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Deskripsi
        JLabel description = new JLabel(
            "Catat tugas, atur waktu belajar, selesai tepat waktu."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 23));
        description.setForeground(new Color(225, 228, 255));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Progress Bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(false);
        progressBar.setForeground(Color.WHITE);
        progressBar.setBackground(new Color(105, 119, 215));
        progressBar.setBorderPainted(false);
        progressBar.setMaximumSize(new Dimension(365, 9));
        progressBar.setPreferredSize(new Dimension(365, 9));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Loading Text
        loadingText = new JLabel("Memuat aplikasi...");
        loadingText.setFont(new Font("Arial", Font.PLAIN, 17));
        loadingText.setForeground(new Color(225, 228, 255));
        loadingText.setAlignmentX(Component.CENTER_ALIGNMENT);

        // nambahin icon
        content.add(icon);
        content.add(Box.createVerticalStrut(35));
        content.add(title);
        content.add(Box.createVerticalStrut(15));
        content.add(description);
        content.add(Box.createVerticalStrut(55));
        content.add(progressBar);
        content.add(Box.createVerticalStrut(18));
        content.add(loadingText);

        mainPanel.add(content);

        add(mainPanel);

        // Fullscreen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);

        // Animasi Loading
        timer = new Timer(35, e -> {
            progress++;

            progressBar.setValue(progress);

            if (progress >= 100) {
                timer.stop();
                loadingText.setText("Berhasil memuat aplikasi!");

                Timer delay = new Timer(500, event -> {
                    dispose();

                    // Pindah ke halaman Login
                    new Login().setVisible(true);
                });

                delay.setRepeats(false);
                delay.start();
            }
        });

        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoadingScreen();
        });
    }
}
