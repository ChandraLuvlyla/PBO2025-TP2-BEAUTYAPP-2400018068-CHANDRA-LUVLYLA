import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class MakeupMenu extends JFrame {
    private MakeupService selectedMakeup;
    private List<MakeupService> makeupServices;
    private ButtonGroup makeupGroup;

    public MakeupMenu() {
        setTitle("Makeup Menu");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        makeupServices = new ArrayList<>();
        makeupServices.add(new MakeupService("Igari", 200000));
        makeupServices.add(new MakeupService("Douyin", 350000));
        makeupServices.add(new MakeupService("Bold", 400000));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("Makeup Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(128, 0, 64));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel makeupPanel = new JPanel(new GridLayout(0, 2, 20, 15));
        makeupPanel.setBackground(new Color(255, 240, 245));
        makeupPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        makeupGroup = new ButtonGroup();

        for (MakeupService makeup : makeupServices) {
            JRadioButton makeupButton = new JRadioButton(makeup.getName());
            makeupButton.setFont(new Font("Arial", Font.PLAIN, 16));
            makeupButton.setBackground(new Color(255, 240, 245));
            makeupButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel priceLabel = new JLabel(String.format("%,.0f", makeup.getPrice()));
            priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
            priceLabel.setForeground(new Color(0, 100, 0));
            priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

            makeupGroup.add(makeupButton);
            makeupPanel.add(makeupButton);
            makeupPanel.add(priceLabel);

            makeupButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectedMakeup = makeup;
                }
            });
        }


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(new Color(255, 240, 245));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(199, 21, 133)); // Medium violet red gelap
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createRaisedBevelBorder());
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(100, 35));

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setBackground(new Color(30, 144, 255)); // Dodger blue
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setBorder(BorderFactory.createRaisedBevelBorder());
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextButton.setPreferredSize(new Dimension(100, 35));

        addHoverEffect(backButton, new Color(199, 21, 133));
        addHoverEffect(nextButton, new Color(30, 144, 255));

        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(makeupPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new WelcomeScreen();
            }
        });

        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedMakeup != null) {
                    dispose();
                    new WardrobeMenu(selectedMakeup);
                } else {
                    JOptionPane.showMessageDialog(MakeupMenu.this,
                            "Silakan pilih makeup terlebih dahulu!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                }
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