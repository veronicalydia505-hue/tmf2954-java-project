import javax.swing.*;
import java.awt.*;

public class HomeGUI extends JFrame {

    private String username;

    public HomeGUI(String username) {

        this.username = username;

        setTitle("Java Learning App - Home");
        setSize(400, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(60, 40, 60, 40)
        );

        JLabel title = new JLabel("Java Learning App");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Welcome, " + username);
        welcome.setFont(new Font("Arial", Font.PLAIN, 16));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instruction = new JLabel("Choose Your Learning Module");
        instruction.setFont(new Font("Arial", Font.PLAIN, 14));
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton lessonButton = new JButton("Lesson");
        JButton educationButton = new JButton("Education");

        styleButton(lessonButton);
        styleButton(educationButton);

        lessonButton.addActionListener(e -> {

            LearningGUI learning = new LearningGUI(
                new LessonModule(),
                new EducationModule(),
                username,
                true
            );

            learning.setVisible(true);
            dispose();
        });

        educationButton.addActionListener(e -> {

            LearningGUI learning = new LearningGUI(
                new LessonModule(),
                new EducationModule(),
                username,
                false
            );

            learning.setVisible(true);
            dispose();
        });

        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(welcome);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(instruction);

        mainPanel.add(Box.createVerticalStrut(65));
        mainPanel.add(lessonButton);

        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(educationButton);

        add(mainPanel);
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(new Color(40, 100, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(300, 55));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}