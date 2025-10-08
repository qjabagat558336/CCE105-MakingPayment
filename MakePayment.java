package Pharmacy;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MakePayment extends JFrame {

    private JTextField nameField;
    private JTextField cardField;
    private JTextField amountField;
    private JButton payButton;

    public MakePayment() {
        setTitle("Payment Method");
        setSize(300, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        // Main container with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header panel (maroon)
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(128, 0, 0)); // maroon color
        JLabel titleLabel = new JLabel("Payment Method");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form panel (yellow background)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(255, 255, 153)); // light yellow
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        nameField = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("UM Card No:"), gbc);
        cardField = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(cardField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Amount:"), gbc);
        amountField = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);

        payButton = new JButton("Pay");
        payButton.setBackground(new Color(128, 0, 0)); // maroon button
        payButton.setForeground(Color.WHITE);
        payButton.setFocusPainted(false);
        payButton.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        formPanel.add(payButton, gbc);

        // Add action listeners
        nameField.addActionListener(e -> cardField.requestFocusInWindow());
        cardField.addActionListener(e -> amountField.requestFocusInWindow());
        amountField.addActionListener(e -> payButton.doClick());
        payButton.addActionListener(e -> processPayment());

        mainPanel.add(formPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private void processPayment() {
        String name = nameField.getText().trim();
        String card = cardField.getText().trim();
        String amount = amountField.getText().trim();

        if (name.isEmpty() || card.isEmpty() || amount.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill all fields.",
                "Missing Data",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
            "Payment of ₱" + amount + " received from " + name + ".",
            "Payment Successful",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MakePayment().setVisible(true));
    }
}
