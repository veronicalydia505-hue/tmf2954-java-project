
import javax.swing.*;
import java.awt.*;

public class QuizPanel extends JPanel {

    private Quiz quiz;
    private int currentQuestion = 0;
    private Runnable onHome;

    private JLabel questionNumberLabel;
    private JLabel questionLabel;
    private JPanel answerPanel;
    private JButton nextButton;
    private ButtonGroup answerGroup;
    private String selectedAnswer = "";

    public QuizPanel() {

        quiz = new Quiz();

        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);

        // Title
        JLabel titleLabel = new JLabel("HTML Quiz", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        // Question number
        questionNumberLabel = new JLabel("", SwingConstants.CENTER);

        // Question text
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // Answer area
        answerPanel = new JPanel();
        answerPanel.setLayout(new GridLayout(0, 1, 5, 5));
        answerPanel.setBackground(Color.WHITE);

        // Next button
        nextButton = new JButton("Next");
        nextButton.addActionListener(e -> nextQuestion());

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(titleLabel);
        topPanel.add(questionNumberLabel);

        add(topPanel, BorderLayout.NORTH);
        add(questionLabel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(answerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(nextButton);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestions();
        displayQuestion();
    }

    public void setOnHome(Runnable onHome) {
        this.onHome = onHome;
    }

    private void loadQuestions() {

        // MULTIPLE CHOICE QUESTIONS (1-10)

        quiz.addQuestion(new MultipleChoiceQuestion(
            "1. What does HTML stand for?",
            "B",
            new String[]{
                "A. HighText Machine Language",
                "B. HyperText Markup Language",
                "C. Hyper Transfer Main Language",
                "D. Home Tool Markup Language"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "2. Which tag is the root element of an HTML document?",
            "A",
            new String[]{
                "A. <html>",
                "B. <head>",
                "C. <body>",
                "D. <title>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "3. Which HTML element contains the visible page content?",
            "C",
            new String[]{
                "A. <head>",
                "B. <title>",
                "C. <body>",
                "D. <meta>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "4. Which tag creates the largest heading?",
            "B",
            new String[]{
                "A. <h6>",
                "B. <h1>",
                "C. <heading>",
                "D. <head>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "5. Which tag is used to create a paragraph?",
            "D",
            new String[]{
                "A. <para>",
                "B. <text>",
                "C. <h1>",
                "D. <p>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "6. Which HTML tag creates a hyperlink?",
            "A",
            new String[]{
                "A. <a>",
                "B. <link>",
                "C. <href>",
                "D. <url>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "7. Which tag is used to display an image?",
            "C",
            new String[]{
                "A. <picturefile>",
                "B. <image>",
                "C. <img>",
                "D. <photo>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "8. Which attribute specifies the image file location?",
            "B",
            new String[]{
                "A. href",
                "B. src",
                "C. alt",
                "D. link"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "9. Which tag creates an ordered list?",
            "A",
            new String[]{
                "A. <ol>",
                "B. <ul>",
                "C. <li>",
                "D. <list>"
            }
        ));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "10. Which tag inserts a line break?",
            "D",
            new String[]{
                "A. <break>",
                "B. <lb>",
                "C. <line>",
                "D. <br>"
            }
        ));

        // TRUE OR FALSE QUESTIONS (11-20)

        quiz.addQuestion(new TrueFalseQuestion(
            "11. HTML is a markup language used to structure web pages.",
            "True"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "12. HTML tags are normally written inside angle brackets.",
            "True"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "13. The <title> tag displays the main heading inside the webpage body.",
            "False"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "14. The <a> tag is used to create hyperlinks.",
            "True"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "15. The <img> element requires a closing </img> tag in HTML.",
            "False"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "16. The <ul> tag creates an unordered list.",
            "True"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "17. The href attribute is used to specify an image file location.",
            "False"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "18. The <h6> tag represents the largest heading in HTML.",
            "False"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "19. The <p> tag is used to define a paragraph.",
            "True"
        ));

        quiz.addQuestion(new TrueFalseQuestion(
            "20. HTML tag names are case-sensitive.",
            "False"
        ));
    }

    private void displayQuestion() {

        if (currentQuestion >= quiz.getTotalQuestions()) {
            showResults();
            return;
        }

        Question question = quiz.getQuestion(currentQuestion);

        questionNumberLabel.setText(
            "Question " + (currentQuestion + 1) +
            " of " + quiz.getTotalQuestions()
        );

        questionLabel.setText(
            "<html><div style='text-align:center; width:300px;'>"
            + question.getQuestionText() + "</div></html>"
        );

        answerPanel.removeAll();

        answerGroup = new ButtonGroup();
        selectedAnswer = "";

        if (question instanceof MultipleChoiceQuestion) {

            MultipleChoiceQuestion mcq =
                (MultipleChoiceQuestion) question;

            for (String option : mcq.getOptions()) {

                JRadioButton radioButton = new JRadioButton(option);
                radioButton.setBackground(Color.WHITE);

                radioButton.addActionListener(e -> {
                    selectedAnswer = option.substring(0, 1);
                });

                answerGroup.add(radioButton);
                answerPanel.add(radioButton);
            }

        } else {

            JRadioButton trueButton = new JRadioButton("True");
            JRadioButton falseButton = new JRadioButton("False");

            trueButton.setBackground(Color.WHITE);
            falseButton.setBackground(Color.WHITE);

            trueButton.addActionListener(e -> selectedAnswer = "True");
            falseButton.addActionListener(e -> selectedAnswer = "False");

            answerGroup.add(trueButton);
            answerGroup.add(falseButton);

            answerPanel.add(trueButton);
            answerPanel.add(falseButton);
        }

        answerPanel.revalidate();
        answerPanel.repaint();
    }

    private void nextQuestion() {

        if (selectedAnswer.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please select an answer first!",
                "No Answer Selected",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        quiz.submitAnswer(currentQuestion, selectedAnswer);

        currentQuestion++;

        displayQuestion();
    }

    private void showResults() {

        int score = quiz.getScore();
        int total = quiz.getTotalQuestions();

        double percentage = quiz.calculatePercentage(score, total);
        String feedback = quiz.getFeedback(percentage);

        String resultMessage =
            "===== HTML QUIZ RESULTS =====\n\n"
            + "Total Questions: " + total + "\n"
            + "Correct Answers: " + score + "\n"
            + String.format("Score: %.1f%%\n\n", percentage)
            + feedback;

        String[] options = {"Try Again", "Home"};

        int choice = JOptionPane.showOptionDialog(
            this,
            resultMessage,
            "HTML Quiz Completed!",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == 0) {

            quiz.resetQuiz();
            currentQuestion = 0;
            nextButton.setEnabled(true);
            displayQuestion();

        } else if (choice == 1) {

            if (onHome != null) {
                onHome.run();
            }
        }
    }
}
