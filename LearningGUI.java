//Create by Veronica Lydia 
//test by FATIN FITYAH BINTI KAMAROL 83850
import javax.swing.*;
import java.awt.*;
import java.net.URI;

public class LearningGUI extends JFrame {

    private LessonModule lesson;
    private EducationModule education;
    private String username;

    private boolean showLessons;
    private int currentNumber = 0;

    private JLabel titleLabel;
    private JLabel pageLabel;
    private JTextArea contentArea;

    private JButton previousButton;
    private JButton nextButton;

    public LearningGUI(
        LessonModule lesson,
        EducationModule education,
        String username,
        boolean showLessons
    ) {

        this.lesson = lesson;
        this.education = education;
        this.username = username;
        this.showLessons = showLessons;

        setTitle("Java Learning App");
        setSize(500, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        updateContent();
    }

    private void createGUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(Color.WHITE);

        titleLabel = new JLabel();
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        pageLabel = new JLabel();
        pageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        pageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(titleLabel);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(pageLabel);

        contentArea = new JTextArea();
        contentArea.setFont(new Font("Arial", Font.PLAIN, 15));
        contentArea.setEditable(false);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setBackground(new Color(245, 247, 250));
        contentArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(contentArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        previousButton = new JButton("Previous");
        nextButton = new JButton("Next");

        JButton tutorialButton = new JButton("W3Schools Tutorial");
        JButton videoButton = new JButton("Java Videos");
        JButton backButton = new JButton("Back to Homepage");

        styleButton(previousButton);
        styleButton(nextButton);
        styleButton(tutorialButton);
        styleButton(videoButton);
        styleButton(backButton);

        previousButton.addActionListener(e -> {
            if (currentNumber > 0) {
                currentNumber--;
                updateContent();
            }
        });

        nextButton.addActionListener(e -> {

            int total = getTotalItems();

            if (currentNumber < total - 1) {
                currentNumber++;
                updateContent();
            }
        });

        tutorialButton.addActionListener(e -> openTutorial());

        videoButton.addActionListener(e -> openVideos());

        backButton.addActionListener(e -> {

            HomeGUI home = new HomeGUI(username);
            home.setVisible(true);
            dispose();
        });

        JPanel navigationPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        navigationPanel.setBackground(Color.WHITE);
        navigationPanel.add(previousButton);
        navigationPanel.add(nextButton);

        JPanel resourcePanel = new JPanel(new GridLayout(1, 2, 10, 10));
        resourcePanel.setBackground(Color.WHITE);
        resourcePanel.add(tutorialButton);
        resourcePanel.add(videoButton);

        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 8, 8));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(navigationPanel);
        bottomPanel.add(resourcePanel);
        bottomPanel.add(backButton);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private int getTotalItems() {

        if (showLessons) {
            return lesson.getTotalLessons();
        } else {
            return education.getTotalTopics();
        }
    }

    private void updateContent() {

        if (showLessons) {

            titleLabel.setText(
                lesson.getLessonTitle(currentNumber)
            );

            contentArea.setText(
                lesson.getLessonContent(currentNumber)
            );

            pageLabel.setText(
                "Lesson " + (currentNumber + 1) +
                " of " + lesson.getTotalLessons()
            );

        } else {

            titleLabel.setText(
                education.getTopicTitle(currentNumber)
            );

            contentArea.setText(
                education.getTopicContent(currentNumber)
            );

            pageLabel.setText(
                "Education Topic " + (currentNumber + 1) +
                " of " + education.getTotalTopics()
            );
        }

        previousButton.setEnabled(currentNumber > 0);
        nextButton.setEnabled(currentNumber < getTotalItems() - 1);

        contentArea.setCaretPosition(0);
    }

    private void openTutorial() {

        String url;

        if (showLessons) {
            url = lesson.getTutorialUrl(currentNumber);
        } else {
            url = education.getEducationUrl();
        }

        openWebsite(url);
    }

    private void openVideos() {
        openWebsite(lesson.getVideoUrl());
    }

    private void openWebsite(String url) {

        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to open website."
            );
        }
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(40, 100, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }
}
