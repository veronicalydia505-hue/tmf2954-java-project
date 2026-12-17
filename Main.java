//Created by: VERONICA LYDIA ANAK SANDIN 101275
// Tested by: FATIN FITYAH BINTI KAMAROL 83850


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create application window
            JFrame frame = new JFrame("Java Learning App");
            frame.setSize(400, 700);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Create screen navigation
            CardLayout cards = new CardLayout();
            JPanel root = new JPanel(cards);

            // Student username
            String testUser = "STUDENT";

            // Create application screens
            MainMenu menu = new MainMenu(testUser);
            LearningModule lessons = new LearningModule();
            QuizPanel quizPanel = new QuizPanel();

            // Main Menu Actions
            menu.setOnLearnClick(() -> {
                cards.show(root, "LEARN");
            });

            menu.setOnQuizClick(() -> {
                cards.show(root, "QUIZ");
            });

            menu.setOnLeaderboardClick(() -> {
                JOptionPane.showMessageDialog(
                    frame,
                    "Leaderboard coming soon!",
                    "Leaderboard",
                    JOptionPane.INFORMATION_MESSAGE
                );
            });

            menu.setOnLogoutClick(() -> {

                int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to exit?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    JOptionPane.showMessageDialog(
                        frame,
                        "Goodbye, " + testUser + "!"
                    );

                    System.exit(0);
                }
            });

            // Learning Module Actions
            lessons.setOnHome(() -> {
                cards.show(root, "MENU");
            });

            lessons.setOnStartQuiz(() -> {
                cards.show(root, "QUIZ");
            });

            // Quiz Panel Actions
            quizPanel.setOnHome(() -> {
                cards.show(root, "MENU");
            });

            // Add application screens
            root.add(menu, "MENU");
            root.add(lessons, "LEARN");
            root.add(quizPanel, "QUIZ");

            // Display Main Menu first
            cards.show(root, "MENU");

            // Display application
            frame.add(root);
            frame.setVisible(true);

        });
    }
}


// ========================================
// MAIN MENU CLASS
// ========================================

class MainMenu extends JPanel {

    private Runnable onLearnClick;
    private Runnable onQuizClick;
    private Runnable onLeaderboardClick;
    private Runnable onLogoutClick;

    private final Color DARK_BLUE =
        new Color(30, 55, 90);

    private final Color BLUE =
        new Color(55, 115, 190);

    private final Color LIGHT_BLUE =
        new Color(240, 246, 253);

    private final Color TEXT =
        new Color(45, 55, 70);

    public MainMenu(String username) {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK_BLUE);
        header.setBorder(
            BorderFactory.createEmptyBorder(22, 22, 22, 22)
        );

        JLabel appTitle = new JLabel("JAVA LEARNING APP");
        appTitle.setFont(
            new Font("Arial", Font.BOLD, 19)
        );
        appTitle.setForeground(Color.WHITE);

        JLabel appSubtitle = new JLabel("PROGRAMMING LEARNING PLATFORM");
        appSubtitle.setFont(
            new Font("Arial", Font.PLAIN, 9)
        );
        appSubtitle.setForeground(new Color(210, 220, 235));

        JPanel headerText = new JPanel(
            new GridLayout(2, 1, 3, 3)
        );

        headerText.setOpaque(false);
        headerText.add(appTitle);
        headerText.add(appSubtitle);

        header.add(headerText, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel content = new JPanel();
        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(Color.WHITE);
        content.setBorder(
            BorderFactory.createEmptyBorder(30, 22, 25, 22)
        );

        // WELCOME SECTION
        JLabel welcomeLabel = new JLabel(
            "Welcome, " + username + "!"
        );

        welcomeLabel.setFont(
            new Font("Arial", Font.BOLD, 23)
        );
        welcomeLabel.setForeground(TEXT);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(
            "<html>Develop your Java programming skills " +
            "through lessons and quizzes.</html>"
        );

        descriptionLabel.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );
        descriptionLabel.setForeground(Color.GRAY);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(welcomeLabel);
        content.add(Box.createVerticalStrut(8));
        content.add(descriptionLabel);
        content.add(Box.createVerticalStrut(28));

        // SECTION TITLE
        JLabel sectionTitle = new JLabel("Learning Activities");

        sectionTitle.setFont(
            new Font("Arial", Font.BOLD, 17)
        );
        sectionTitle.setForeground(TEXT);
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(sectionTitle);
        content.add(Box.createVerticalStrut(15));

        // LEARNING MODULE CARD
        JPanel learningCard = createCard(
            "Learning Module",
            "Explore 10 Java lessons with explanations, " +
            "programming examples and learning resources.",
            "Start Learning"
        );

        JButton learnButton =
            (JButton) learningCard.getClientProperty("button");

        learnButton.addActionListener(e -> {
            if (onLearnClick != null) {
                onLearnClick.run();
            }
        });

        content.add(learningCard);
        content.add(Box.createVerticalStrut(15));

        // QUIZ CARD
        JPanel quizCard = createCard(
            "Java Quiz",
            "Test your knowledge of Java programming " +
            "through multiple-choice questions.",
            "Take Quiz"
        );

        JButton quizButton =
            (JButton) quizCard.getClientProperty("button");

        quizButton.addActionListener(e -> {
            if (onQuizClick != null) {
                onQuizClick.run();
            }
        });

        content.add(quizCard);
        content.add(Box.createVerticalStrut(15));

        // LEADERBOARD CARD
        JPanel leaderboardCard = createCard(
            "Leaderboard",
            "View student rankings and compare learning " +
            "performance with other students.",
            "View Leaderboard"
        );

        JButton leaderboardButton =
            (JButton) leaderboardCard.getClientProperty("button");

        leaderboardButton.addActionListener(e -> {
            if (onLeaderboardClick != null) {
                onLeaderboardClick.run();
            }
        });

        content.add(leaderboardCard);
        content.add(Box.createVerticalStrut(25));

        // LEARNING INFORMATION
        JPanel informationPanel = new JPanel(
            new BorderLayout(5, 8)
        );

        informationPanel.setBackground(LIGHT_BLUE);
        informationPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        informationPanel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 85)
        );

        informationPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel informationTitle = new JLabel(
            "Your Learning Journey"
        );

        informationTitle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );
        informationTitle.setForeground(DARK_BLUE);

        JLabel informationText = new JLabel(
            "10 Java lessons available to explore."
        );

        informationText.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );
        informationText.setForeground(TEXT);

        informationPanel.add(
            informationTitle,
            BorderLayout.NORTH
        );

        informationPanel.add(
            informationText,
            BorderLayout.CENTER
        );

        content.add(informationPanel);
        content.add(Box.createVerticalStrut(20));

        // LOGOUT BUTTON
        JButton logoutButton = new JButton("Logout");

        styleButton(
            logoutButton,
            new Color(235, 238, 243),
            TEXT
        );

        logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 42)
        );

        logoutButton.addActionListener(e -> {
            if (onLogoutClick != null) {
                onLogoutClick.run();
            }
        });

        content.add(logoutButton);

        // SCROLL PANEL
        JScrollPane scrollPane = new JScrollPane(content);

        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar().setUnitIncrement(15);

        add(scrollPane, BorderLayout.CENTER);
    }


    // CREATE INTERACTIVE CARD
    private JPanel createCard(
        String title,
        String description,
        String buttonText
    ) {

        JPanel card = new JPanel();

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(220, 228, 238),
                    1
                ),
                BorderFactory.createEmptyBorder(
                    16, 16, 16, 16
                )
            )
        );

        card.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 155)
        );

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        titleLabel.setForeground(DARK_BLUE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(
            "<html><div style='width:260px'>" +
            description +
            "</div></html>"
        );

        descriptionLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        descriptionLabel.setForeground(Color.GRAY);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton actionButton = new JButton(buttonText);

        styleButton(
            actionButton,
            BLUE,
            Color.WHITE
        );

        actionButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        actionButton.setMaximumSize(
            new Dimension(165, 35)
        );

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(descriptionLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(actionButton);

        card.putClientProperty("button", actionButton);

        // Card hover effect
        card.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                card.setBackground(LIGHT_BLUE);
            }

            public void mouseExited(MouseEvent e) {
                card.setBackground(Color.WHITE);
            }
        });

        return card;
    }


    // BUTTON DESIGN AND HOVER EFFECT
    private void styleButton(
        JButton button,
        Color background,
        Color foreground
    ) {

        button.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        button.setBackground(background);
        button.setForeground(foreground);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        Color hoverColor = background.darker();

        button.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(background);
            }
        });
    }


    // CALLBACK METHODS
    public void setOnLearnClick(Runnable action) {
        onLearnClick = action;
    }

    public void setOnQuizClick(Runnable action) {
        onQuizClick = action;
    }

    public void setOnLeaderboardClick(Runnable action) {
        onLeaderboardClick = action;
    }

    public void setOnLogoutClick(Runnable action) {
        onLogoutClick = action;
    }
}
