import javax.swing.*;
import java.awt.*;

public class HomeGUI extends JFrame {

    private String username;

    public HomeGUI(String username) {

        this.username = username;

        setTitle("Java Learning App - Homepage");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));

        JLabel title = new JLabel("Welcome, " + username);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Choose your learning section");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton lessonButton = new JButton("Lesson");
        JButton educationButton = new JButton("Education");

        JButton quizButton = new JButton("Quiz");

        styleButton(lessonButton);
        styleButton(educationButton);
        styleButton(quizButton);

        lessonButton.addActionListener(e -> {
            new LearningGUI(
                    new LessonModule(),
                    new EducationModule(),
                    username,
                    true
            ).setVisible(true);

            dispose();
        });

        educationButton.addActionListener(e -> {
            new LearningGUI(
                    new LessonModule(),
                    new EducationModule(),
                    username,
                    false
            ).setVisible(true);

            dispose();
        });

        quizButton.addActionListener(e -> {
            new QuizGUI(username).setVisible(true);
            dispose();
        });

        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(70));
        mainPanel.add(lessonButton);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(educationButton);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(quizButton);

        add(mainPanel);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(45, 105, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(300, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}
