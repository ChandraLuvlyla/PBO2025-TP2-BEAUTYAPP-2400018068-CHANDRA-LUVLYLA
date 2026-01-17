import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WelcomeScreen extends JFrame {
    public WelcomeScreen() {
        setTitle("Beauty App");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titleLabel = new JLabel("Selamat Datang Di Beauty App");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(128, 0, 64));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("<html><div style='text-align: center;'>Sebelum datang di studio kami,<br>pilih dulu ya makeup + wardrobe yang diinginkan </div></html>");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(80, 80, 80));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(255, 182, 193));
        separator.setPreferredSize(new Dimension(400, 2));

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 15, 15));
        buttonPanel.setBackground(new Color(255, 240, 245));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 0, 50));

        JButton makeupButton = new JButton("Makeup");
        makeupButton.setFont(new Font("Arial", Font.BOLD, 18));
        makeupButton.setBackground(new Color(219, 112, 147)); // Medium violet red - lebih gelap
        makeupButton.setForeground(Color.WHITE); // Tulisan putih
        makeupButton.setFocusPainted(false);
        makeupButton.setBorder(BorderFactory.createRaisedBevelBorder());
        makeupButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        makeupButton.setPreferredSize(new Dimension(200, 50));


        JButton wardrobeButton = new JButton("Wardrobe");
        wardrobeButton.setFont(new Font("Arial", Font.BOLD, 18));
        wardrobeButton.setBackground(new Color(186, 85, 211));
        wardrobeButton.setForeground(Color.WHITE);
        wardrobeButton.setFocusPainted(false);
        wardrobeButton.setBorder(BorderFactory.createRaisedBevelBorder());
        wardrobeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        wardrobeButton.setPreferredSize(new Dimension(200, 50));


        addHoverEffect(makeupButton, new Color(219, 112, 147));
        addHoverEffect(wardrobeButton, new Color(186, 85, 211));

        buttonPanel.add(makeupButton);
        buttonPanel.add(wardrobeButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(new Color(255, 240, 245));
        centerPanel.add(subtitleLabel, BorderLayout.NORTH);
        centerPanel.add(separator, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);


        makeupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MakeupMenu();
            }
        });

        wardrobeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new WardrobeMenu();
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private void addHoverEffect(JButton button, Color baseColor) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });
    }
}