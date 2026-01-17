import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExitMenu extends JFrame {
    public ExitMenu() {
        setTitle("Exit Menu");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 30, 40, 30));

        JLabel thankYouLabel = new JLabel(
                "<html><div style='text-align: center;'>" +
                        "<font size='5'>Terima kasih sudah menggunakan layanan kami,</font><br>" +
                        "<font size='5'>Kami tunggu kedatangan Anda ^^</font>" +
                        "</div></html>",
                SwingConstants.CENTER
        );
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 18));
        thankYouLabel.setForeground(new Color(128, 0, 64));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        buttonPanel.setBackground(new Color(255, 240, 245));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(70, 130, 180));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createRaisedBevelBorder());
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(120, 40));

        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 14));
        homeButton.setBackground(new Color(60, 179, 113));
        homeButton.setForeground(Color.WHITE);
        homeButton.setFocusPainted(false);
        homeButton.setBorder(BorderFactory.createRaisedBevelBorder());
        homeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        homeButton.setPreferredSize(new Dimension(120, 40));

        addHoverEffect(backButton, new Color(70, 130, 180));
        addHoverEffect(homeButton, new Color(60, 179, 113));

        buttonPanel.add(backButton);
        buttonPanel.add(homeButton);

        mainPanel.add(thankYouLabel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new WelcomeScreen();
            }
        });

        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new WelcomeScreen();
            }
        });

        setVisible(true);
    }

    private void addHoverEffect(JButton button, Color baseColor) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.darker());
                button.setForeground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
                button.setForeground(Color.WHITE);
            }
        });
    }
}