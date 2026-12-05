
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
        JLabel titleLabel = new JLabel("Java Quiz", SwingConstants.CENTER);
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

    quiz.addQuestion(new MultipleChoiceQuestion(
        "1. Which keyword is used to create a class in Java?",
        "B",
        new String[]{"A. method", "B. class", "C. object", "D. public"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "2. Which method is the starting point of a Java program?",
        "A",
        new String[]{"A. main()", "B. start()", "C. run()", "D. begin()"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "3. Which data type stores whole numbers?",
        "C",
        new String[]{"A. double", "B. String", "C. int", "D. boolean"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "4. Which symbol ends a Java statement?",
        "A",
        new String[]{"A. ;", "B. :", "C. .", "D. ,"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "5. Which keyword is used to create an object?",
        "D",
        new String[]{"A. class", "B. this", "C. void", "D. new"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "6. Which data type stores true or false?",
        "B",
        new String[]{"A. int", "B. boolean", "C. char", "D. String"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "7. Which symbol is used for single-line comments?",
        "C",
        new String[]{"A. /*", "B. #", "C. //", "D. <!--"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "8. Which keyword is used for inheritance?",
        "A",
        new String[]{"A. extends", "B. implements", "C. import", "D. package"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "9. Which keyword is used to implement an interface?",
        "B",
        new String[]{"A. extends", "B. implements", "C. interface", "D. super"}
    ));

    quiz.addQuestion(new MultipleChoiceQuestion(
        "10. Which method displays text in the console?",
        "D",
        new String[]{"A. System.input()", "B. print.text()", "C. display()", "D. System.out.println()"}
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "11. Java is an object-oriented programming language.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "12. The int data type is used to store decimal numbers.",
        "False"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "13. A Java class can contain methods.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "14. String is a primitive data type in Java.",
        "False"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "15. The main method is commonly used as the entry point of a Java application.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "16. Java is case-sensitive.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "17. The keyword extends is used to implement an interface.",
        "False"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "18. An array can store multiple values of the same type.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "19. The boolean data type stores only true or false values.",
        "True"
    ));

    quiz.addQuestion(new TrueFalseQuestion(
        "20. A constructor must have a return type such as void.",
        "False"
    ));
}


private void displayQuestion() {

    // Stop when all questions have been answered
    if (currentQuestion >= quiz.getTotalQuestions()) {
        showResults();
        return;
    }

    Question question = quiz.getQuestion(currentQuestion);

    questionNumberLabel.setText(
        "Question " + (currentQuestion + 1) +
        " of " + quiz.getTotalQuestions()
    );

    questionLabel.setText("<html><div style='text-align:center; width:300px;'>"
            + question.getQuestionText() + "</div></html>");

    answerPanel.removeAll();

    answerGroup = new ButtonGroup();
    selectedAnswer = "";

    if (question instanceof MultipleChoiceQuestion) {

        MultipleChoiceQuestion mcq = (MultipleChoiceQuestion) question;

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

    // Check whether the user selected an answer
    if (selectedAnswer.isEmpty()) {
        JOptionPane.showMessageDialog(
            this,
            "Please select an answer first!",
            "No Answer Selected",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // Submit answer without showing correct or incorrect feedback
    quiz.submitAnswer(currentQuestion, selectedAnswer);

    // Move to the next question
    currentQuestion++;

    displayQuestion();
}
 

private void showResults() {

    int score = quiz.getScore();
    int total = quiz.getTotalQuestions();

    double percentage = quiz.calculatePercentage(score, total);
    String feedback = quiz.getFeedback(percentage);

    String resultMessage = "===== QUIZ RESULTS =====\n\n"
            + "Total Questions: " + total + "\n"
            + "Correct Answers: " + score + "\n"
            + String.format("Score: %.1f%%\n\n", percentage)
            + feedback;

    String[] options = {"Try Again", "Home"};

    int choice = JOptionPane.showOptionDialog(
        this,
        resultMessage,
        "Quiz Completed!",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choice == 0) {
        // Restart quiz
        quiz.resetQuiz();
        currentQuestion = 0;
        nextButton.setEnabled(true);
        displayQuestion();

    } else if (choice == 1) {
        // Return to Main Menu
        if (onHome != null) {
            onHome.run();
        }
    }
}

}
