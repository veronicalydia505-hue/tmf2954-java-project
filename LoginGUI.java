//Create by Veronica Lydia 
//test by FATIN FITYAH BINTI KAMAROL 83850

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class LoginGUI extends JFrame {

    private JTextField nameField;
    private JButton registerButton;
    private JButton loginButton;

    private static Set<String> registeredNames = new HashSet<>();

    public LoginGUI() {

        setTitle("Java Learning App - Login");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 40, 50, 40));

        JLabel title = new JLabel("Java Learning App");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter your name to continue");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(320, 40));
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));

        registerButton = new JButton("Register");
        loginButton = new JButton("Login");

        styleButton(registerButton);
        styleButton(loginButton);

        registerButton.addActionListener(e -> registerUser());
        loginButton.addActionListener(e -> loginUser());

        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(50));
        mainPanel.add(nameLabel);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(nameField);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(registerButton);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(loginButton);

        add(mainPanel);
    }

    private void registerUser() {

        String username = nameField.getText().trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your name.");
            return;
        }

        if (registeredNames.contains(username.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                    "This name is already registered. Please login.");
            return;
        }

        registeredNames.add(username.toLowerCase());

        JOptionPane.showMessageDialog(this,
                "Registration successful!");

        openHomepage(username);
    }

    private void loginUser() {

        String username = nameField.getText().trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your name.");
            return;
        }

        if (!registeredNames.contains(username.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                    "Name not found. Please register first.");
            return;
        }

        openHomepage(username);
    }

    private void openHomepage(String username) {
        new HomeGUI(username).setVisible(true);
        dispose();
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(45, 105, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(320, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}
