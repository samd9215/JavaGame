package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JFrame {
    private JLabel titleLabel;
    private int titleY = 20;
    private boolean movingDown = true;

    public MainMenu() {
        setTitle("Shoot N GO! - Main Menu");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Background panel with gamecover.png
        JLabel background = new JLabel(new ImageIcon("data/gamecover.png"));
        background.setBounds(0, 0, 800, 800);
        setContentPane(background);
        background.setLayout(null); // Let us position elements freely on top of the image

        // Title label
        titleLabel = new JLabel("Shoot N GO!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(220, titleY, 400, 60);
        background.add(titleLabel);

        // Start button
        JButton startButton = new JButton("Start Game");
        startButton.setBounds(300, 600, 200, 40);
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        background.add(startButton);

        // Exit button
        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(300, 660, 200, 40);
        exitButton.setFont(new Font("Arial", Font.BOLD, 20));
        background.add(exitButton);

        // Button actions
        startButton.addActionListener(e -> {
            dispose(); // Close menu
            new JavaGame(); // Launch game
        });

        exitButton.addActionListener(e -> System.exit(0));

        // Title
        Timer animationTimer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (movingDown) {
                    titleY++;
                    if (titleY >= 60) movingDown = false;
                } else {
                    titleY--;
                    if (titleY <= 20) movingDown = true;
                }
                titleLabel.setBounds(220, titleY, 400, 60);
            }
        });
        animationTimer.start();

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}
