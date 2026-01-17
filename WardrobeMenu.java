import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class WardrobeMenu extends JFrame {
    private MakeupService selectedMakeup;
    private WardrobeService selectedWardrobe;
    private List<WardrobeService> wardrobeServices;
    private ButtonGroup wardrobeGroup;

    public WardrobeMenu() {
        this(null);
    }

    public WardrobeMenu(MakeupService selectedMakeup) {
        this.selectedMakeup = selectedMakeup;

        setTitle("Wardrobe Menu");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        wardrobeServices = new ArrayList<>();
        wardrobeServices.add(new WardrobeService("Y2k", 255000));
        wardrobeServices.add(new WardrobeService("Coquette", 200000));
        wardrobeServices.add(new WardrobeService("Vintage", 350000));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 240, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("Wardrobe Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(128, 0, 64));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel wardrobePanel = new JPanel(new GridLayout(0, 2, 20, 15));
        wardrobePanel.setBackground(new Color(255, 240, 245));
        wardrobePanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        wardrobeGroup = new ButtonGroup();

        for (WardrobeService wardrobe : wardrobeServices) {
            JRadioButton wardrobeButton = new JRadioButton(wardrobe.getName());
            wardrobeButton.setFont(new Font("Arial", Font.PLAIN, 16));
            wardrobeButton.setBackground(new Color(255, 240, 245));
            wardrobeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel priceLabel = new JLabel(String.format("%,.0f", wardrobe.getPrice()));
            priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
            priceLabel.setForeground(new Color(0, 100, 0));
            priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

            wardrobeGroup.add(wardrobeButton);
            wardrobePanel.add(wardrobeButton);
            wardrobePanel.add(priceLabel);

            wardrobeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectedWardrobe = wardrobe;
                }
            });
        }

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(new Color(255, 240, 245));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(199, 21, 133));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createRaisedBevelBorder());
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(100, 35));

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setBackground(new Color(30, 144, 255));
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
        mainPanel.add(wardrobePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                if (selectedMakeup != null) {
                    new MakeupMenu();
                } else {
                    new WelcomeScreen();
                }
            }
        });

        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedWardrobe != null) {
                    dispose();
                    new BookingMenu(selectedMakeup, selectedWardrobe);
                } else {
                    JOptionPane.showMessageDialog(WardrobeMenu.this,
                            "Silakan pilih wardrobe terlebih dahulu!",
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