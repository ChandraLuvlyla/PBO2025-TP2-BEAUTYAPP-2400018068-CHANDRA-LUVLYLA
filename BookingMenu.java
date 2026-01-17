import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookingMenu extends JFrame {
    private MakeupService selectedMakeup;
    private WardrobeService selectedWardrobe;

    public BookingMenu(MakeupService selectedMakeup, WardrobeService selectedWardrobe) {
        this.selectedMakeup = selectedMakeup;
        this.selectedWardrobe = selectedWardrobe;

        setTitle("Booking Menu");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(255, 240, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("# Booking Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(128, 0, 64));
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        formPanel.setBackground(new Color(255, 240, 245));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 182, 193), 2),
                "Booking",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(128, 0, 64)
        ));

        JLabel nameLabel = new JLabel("Nama:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField nameField = new JTextField("Aneema");

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField emailField = new JTextField("aneema@gmail.com");

        JLabel bookingDateLabel = new JLabel("Tanggal Booking:");
        bookingDateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField bookingDateField = new JTextField("11-01-2026");

        JLabel serviceDateLabel = new JLabel("Untuk waktu:");
        serviceDateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField serviceDateField = new JTextField("12-01-2026");

        for (JTextField field : new JTextField[]{nameField, emailField, bookingDateField, serviceDateField}) {
            field.setFont(new Font("Arial", Font.PLAIN, 14));
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200)),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
        }

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(bookingDateLabel);
        formPanel.add(bookingDateField);
        formPanel.add(serviceDateLabel);
        formPanel.add(serviceDateField);

        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(135, 206, 250), 2),
                "Item Yang Dipilih",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(0, 100, 200)
        ));

        JTextArea summaryText = new JTextArea();
        summaryText.setEditable(false);
        summaryText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        summaryText.setBackground(Color.WHITE);
        summaryText.setMargin(new Insets(10, 10, 10, 10));

        StringBuilder summary = new StringBuilder();
        summary.append("Makeup:\n");
        if (selectedMakeup != null) {
            summary.append("  - ").append(selectedMakeup.getName())
                    .append("    ").append(String.format("%,.0f", selectedMakeup.getPrice())).append("\n");
        }

        summary.append("Wardrobe\n");
        if (selectedWardrobe != null) {
            summary.append("  - ").append(selectedWardrobe.getName())
                    .append("    ").append(String.format("%,.0f", selectedWardrobe.getPrice())).append("\n");
        }

        double total = 0;
        if (selectedMakeup != null) total += selectedMakeup.getPrice();
        if (selectedWardrobe != null) total += selectedWardrobe.getPrice();

        summary.append("Total    ").append(String.format("%,.0f", total));

        summaryText.setText(summary.toString());
        summaryPanel.add(summaryText, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setBackground(new Color(255, 240, 245));

        JButton cancelButton = new JButton("Batalkan");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setBackground(new Color(178, 34, 34)); // Firebrick - merah gelap
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createRaisedBevelBorder());
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setPreferredSize(new Dimension(120, 40));

        JButton confirmButton = new JButton("Konfirmasi");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.setBackground(new Color(34, 139, 34)); // Forest green - hijau gelap
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFocusPainted(false);
        confirmButton.setBorder(BorderFactory.createRaisedBevelBorder());
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        confirmButton.setPreferredSize(new Dimension(120, 40));

        addHoverEffect(cancelButton, new Color(178, 34, 34));
        addHoverEffect(confirmButton, new Color(34, 139, 34));

        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        buttonContainer.setBackground(new Color(255, 240, 245));
        buttonContainer.add(cancelButton);
        buttonContainer.add(confirmButton);

        buttonPanel.add(buttonContainer, BorderLayout.CENTER);

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(new Color(255, 240, 245));
        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(summaryPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(BookingMenu.this,
                        "Apakah Anda yakin ingin membatalkan booking?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    dispose();
                    new WelcomeScreen();
                }
            }
        });

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();

                if (name.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(BookingMenu.this,
                            "Silakan isi nama dan email terlebih dahulu!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Booking booking = new Booking(name, email,
                        bookingDateField.getText(),
                        serviceDateField.getText());
                booking.setSelectedMakeup(selectedMakeup);
                booking.setSelectedWardrobe(selectedWardrobe);

                JOptionPane.showMessageDialog(BookingMenu.this,
                        "Booking berhasil dikonfirmasi!\n\n" + booking.getBookingSummary(),
                        "Booking Sukses",
                        JOptionPane.INFORMATION_MESSAGE);

                dispose();
                new ExitMenu();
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