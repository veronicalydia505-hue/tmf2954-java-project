//Created by: FATIN FITYAH BINTI KAMAROL 83850
//Tested by:Veronica 

import javax.swing.*;
import java.awt.*;

// Quiz screens: start -> question -> result (CardLayout).
// Gamification: 30 second timer, points, badge, leaderboard (scores.txt).
public class QuizPanel extends JPanel {

    private static final int SECONDS_PER_QUESTION = 30;
    private static final Color BLUE = new Color(45, 105, 180);

    private static final String START = "start";
    private static final String QUESTION = "question";
    private static final String RESULT = "result";

    private final String username;
    private final Quiz quiz = new Quiz();
    private Runnable onHome;

    private final CardLayout cards = new CardLayout();
    private final JPanel cardPanel = new JPanel(cards);

    // start screen
    private JLabel bestLabel;

    // question screen
    private JLabel questionNumberLabel;
    private JLabel timerLabel;
    private JLabel pointsLabel;
    private JProgressBar progressBar;
    private JTextArea questionLabel;
    private JPanel answerPanel;
    private JLabel feedbackLabel;
    private JButton actionButton;
    private ButtonGroup answerGroup;
    private JTextField fillField;
    private String selectedAnswer = "";

    private Timer timer;
    private int secondsLeft;
    private int currentQuestion = 0;
    private boolean answered = false;

    // result screen
    private JLabel resultTitle;
    private JLabel resultScore;
    private JLabel resultFeedback;
    private JLabel resultBadge;
    private JLabel resultPoints;
    private JTextArea leaderboardArea;
    private JLabel savedLabel;

    public QuizPanel(String username) {

        this.username = username;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        loadQuestions();

        cardPanel.setBackground(Color.WHITE);
        cardPanel.add(createStartPanel(), START);
        cardPanel.add(createQuestionPanel(), QUESTION);
        cardPanel.add(createResultPanel(), RESULT);
        add(cardPanel, BorderLayout.CENTER);

        cards.show(cardPanel, START);
    }

    public void setOnHome(Runnable onHome) {
        this.onHome = onHome;
    }

    // ------------------------------------------------------------------
    // Questions (Java topics, same as the lessons)
    // ------------------------------------------------------------------
    private void loadQuestions() {

        // MULTIPLE CHOICE (1-10)
        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which method is the entry point of a Java program?", "B",
            new String[]{"A. start()", "B. main()", "C. run()", "D. init()"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which statement prints text and then moves to a new line?", "B",
            new String[]{"A. System.out.print()", "B. System.out.println()",
                         "C. System.out.write()", "D. System.out.line()"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which data type is used to store whole numbers?", "A",
            new String[]{"A. int", "B. double", "C. boolean", "D. String"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which data type stores only true or false?", "C",
            new String[]{"A. int", "B. char", "C. boolean", "D. String"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "What is the result of 10 % 3 ?", "A",
            new String[]{"A. 1", "B. 3", "C. 0", "D. 3.33"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which keyword runs when the if condition is false?", "D",
            new String[]{"A. then", "B. otherwise", "C. elseif", "D. else"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which statement selects one option from many choices?", "A",
            new String[]{"A. switch", "B. for", "C. while", "D. return"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "How many times does this loop run?\nfor (int i = 1; i <= 5; i++)", "C",
            new String[]{"A. 4", "B. 6", "C. 5", "D. 1"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which keyword is used for a method that returns nothing?", "B",
            new String[]{"A. null", "B. void", "C. empty", "D. none"}));

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which is the correct way to declare a text variable?", "D",
            new String[]{"A. string name = 'Alex';", "B. Str name = \"Alex\";",
                         "C. name = String \"Alex\";", "D. String name = \"Alex\";"}));

        // TRUE / FALSE (11-16)
        quiz.addQuestion(new TrueFalseQuestion(
            "Java is an object-oriented programming language.", "True"));

        quiz.addQuestion(new TrueFalseQuestion(
            "Java statements normally end with a semicolon (;).", "True"));

        quiz.addQuestion(new TrueFalseQuestion(
            "The double data type can only store whole numbers.", "False"));

        quiz.addQuestion(new TrueFalseQuestion(
            "A break statement can stop a switch case from running into the next case.",
            "True"));

        quiz.addQuestion(new TrueFalseQuestion(
            "Java and JavaScript are the same language.", "False"));

        quiz.addQuestion(new TrueFalseQuestion(
            "Every Java method must return a value.", "False"));

        // FILL IN THE BLANK (17-22)
        quiz.addQuestion(new FillInTheBlankQuestion(
            "Complete the code:  System.out.______(\"Hello\");", "println|print"));

        quiz.addQuestion(new FillInTheBlankQuestion(
            "The data type used to store text in Java is ______.", "String"));

        quiz.addQuestion(new FillInTheBlankQuestion(
            "The operator ______ gives the remainder of a division.", "%"));

        quiz.addQuestion(new FillInTheBlankQuestion(
            "A ______ loop repeats code using a counter (for, while or do-while?).",
            "for"));

        quiz.addQuestion(new FillInTheBlankQuestion(
            "Java programs run on the ______ (3-letter abbreviation).", "JVM"));

        quiz.addQuestion(new FillInTheBlankQuestion(
            "Complete the code:  ______ age = 20;  (whole number type)", "int"));
    }

    // ------------------------------------------------------------------
    // Start screen
    // ------------------------------------------------------------------
    private JPanel createStartPanel() {

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(60, 40, 40, 40));

        JLabel title = new JLabel("Java Quiz");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // one centered label per line (centers reliably in BoxLayout)
        JLabel info1 = centeredLabel(quiz.getTotalQuestions() + " questions", 15, Font.PLAIN);
        JLabel info2 = centeredLabel(SECONDS_PER_QUESTION + " seconds per question", 15, Font.PLAIN);
        JLabel info3 = centeredLabel("Earn points and a star badge!", 15, Font.PLAIN);

        bestLabel = new JLabel();
        bestLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        bestLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        refreshBest();

        JButton startButton = new JButton("Start Quiz");
        JButton boardButton = new JButton("Leaderboard");
        JButton homeButton = new JButton("Back to Homepage");
        styleButton(startButton);
        styleButton(boardButton);
        styleButton(homeButton);

        startButton.addActionListener(e -> startQuiz());
        boardButton.addActionListener(e -> JOptionPane.showMessageDialog(
            this, ScoreManager.getLeaderboardText(10),
            "Leaderboard - Top 10", JOptionPane.INFORMATION_MESSAGE));
        homeButton.addActionListener(e -> goHome());

        p.add(title);
        p.add(Box.createVerticalStrut(20));
        p.add(info1);
        p.add(Box.createVerticalStrut(4));
        p.add(info2);
        p.add(Box.createVerticalStrut(4));
        p.add(info3);
        p.add(Box.createVerticalStrut(20));
        p.add(bestLabel);
        p.add(Box.createVerticalStrut(40));
        p.add(startButton);
        p.add(Box.createVerticalStrut(15));
        p.add(boardButton);
        p.add(Box.createVerticalStrut(15));
        p.add(homeButton);
        return p;
    }

    private void refreshBest() {
        int best = ScoreManager.getBestPoints(username);
        bestLabel.setText(best > 0
            ? "Your best: " + best + " points"
            : "Hi " + username + "! Good luck!");
    }

    // ------------------------------------------------------------------
    // Question screen
    // ------------------------------------------------------------------
    private JPanel createQuestionPanel() {

        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 15));

        timerLabel = new JLabel("", SwingConstants.RIGHT);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 15));

        pointsLabel = new JLabel();
        pointsLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel row1 = new JPanel(new BorderLayout());
        row1.setBackground(Color.WHITE);
        row1.add(questionNumberLabel, BorderLayout.WEST);
        row1.add(timerLabel, BorderLayout.EAST);

        progressBar = new JProgressBar(0, quiz.getTotalQuestions());
        progressBar.setForeground(BLUE);

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(Color.WHITE);
        top.add(row1);
        top.add(Box.createVerticalStrut(6));
        top.add(progressBar);
        top.add(Box.createVerticalStrut(6));
        top.add(pointsLabel);
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);
        progressBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        pointsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        questionLabel = new JTextArea();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        questionLabel.setEditable(false);
        questionLabel.setLineWrap(true);
        questionLabel.setWrapStyleWord(true);
        questionLabel.setOpaque(false);

        answerPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        answerPanel.setBackground(Color.WHITE);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(Color.WHITE);
        center.add(questionLabel, BorderLayout.NORTH);
        JPanel answerHolder = new JPanel(new BorderLayout());
        answerHolder.setBackground(Color.WHITE);
        answerHolder.add(answerPanel, BorderLayout.NORTH);
        center.add(answerHolder, BorderLayout.CENTER);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 14));

        actionButton = new JButton("Submit");
        styleButton(actionButton);
        actionButton.addActionListener(e -> onActionButton());

        JPanel bottom = new JPanel(new GridLayout(2, 1, 8, 8));
        bottom.setBackground(Color.WHITE);
        bottom.add(feedbackLabel);
        bottom.add(actionButton);

        p.add(top, BorderLayout.NORTH);
        p.add(center, BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);

        timer = new Timer(1000, e -> tick());
        return p;
    }

    private void startQuiz() {
        quiz.resetQuiz();
        quiz.shuffleQuestions();
        currentQuestion = 0;
        displayQuestion();
        cards.show(cardPanel, QUESTION);
    }

    private void displayQuestion() {

        Question question = quiz.getQuestion(currentQuestion);

        answered = false;
        selectedAnswer = "";
        feedbackLabel.setText(" ");
        actionButton.setText("Submit");

        questionNumberLabel.setText("Question " + (currentQuestion + 1)
            + " of " + quiz.getTotalQuestions());
        progressBar.setValue(currentQuestion);
        pointsLabel.setText("Points: " + quiz.getPoints());

        questionLabel.setText(question.getQuestionText());

        answerPanel.removeAll();
        answerGroup = new ButtonGroup();
        fillField = null;

        if (question instanceof MultipleChoiceQuestion) {

            for (String option : ((MultipleChoiceQuestion) question).getOptions()) {
                JRadioButton rb = new JRadioButton(option);
                rb.setBackground(Color.WHITE);
                rb.setFont(new Font("Arial", Font.PLAIN, 14));
                rb.addActionListener(e -> selectedAnswer = option.substring(0, 1));
                answerGroup.add(rb);
                answerPanel.add(rb);
            }

        } else if (question instanceof TrueFalseQuestion) {

            for (String text : new String[]{"True", "False"}) {
                JRadioButton rb = new JRadioButton(text);
                rb.setBackground(Color.WHITE);
                rb.setFont(new Font("Arial", Font.PLAIN, 14));
                rb.addActionListener(e -> selectedAnswer = text);
                answerGroup.add(rb);
                answerPanel.add(rb);
            }

        } else {   // fill in the blank

            fillField = new JTextField();
            fillField.setFont(new Font("Arial", Font.PLAIN, 16));
            fillField.addActionListener(e -> onActionButton());   // Enter key
            answerPanel.add(new JLabel("Type your answer:"));
            answerPanel.add(fillField);
            SwingUtilities.invokeLater(() -> fillField.requestFocusInWindow());
        }

        answerPanel.revalidate();
        answerPanel.repaint();

        secondsLeft = SECONDS_PER_QUESTION;
        updateTimerLabel();
        timer.restart();
    }

    private void tick() {
        secondsLeft--;
        updateTimerLabel();

        if (secondsLeft <= 0) {
            submit(true);   // time is up
        }
    }

    private void updateTimerLabel() {
        timerLabel.setText("Time: " + secondsLeft + "s");
        timerLabel.setForeground(secondsLeft <= 10 ? Color.RED : Color.BLACK);
    }

    private void onActionButton() {
        if (answered) {
            nextQuestion();
        } else {
            submit(false);
        }
    }

    // timeUp = true when the timer reached 0
    private void submit(boolean timeUp) {

        if (answered) {
            return;
        }

        Question question = quiz.getQuestion(currentQuestion);
        String answer = (fillField != null) ? fillField.getText() : selectedAnswer;

        if (!timeUp && (answer == null || answer.trim().isEmpty())) {
            JOptionPane.showMessageDialog(this, "Please answer first!",
                "No Answer", JOptionPane.WARNING_MESSAGE);
            return;
        }

        timer.stop();
        answered = true;

        boolean correct = timeUp
            ? false
            : quiz.submitAnswer(currentQuestion, answer, secondsLeft);

        // lock the inputs
        for (Component c : answerPanel.getComponents()) {
            c.setEnabled(false);
        }

        if (correct) {
            feedbackLabel.setForeground(new Color(0, 130, 0));
            feedbackLabel.setText("Correct!");
        } else {
            feedbackLabel.setForeground(Color.RED);
            feedbackLabel.setText("<html><div style='text-align:center;width:300px;'>"
                + (timeUp ? "Time's up! " : "Wrong. ")
                + "Answer: " + escape(question.getCorrectAnswerText())
                + "</div></html>");
        }

        pointsLabel.setText("Points: " + quiz.getPoints());
        boolean last = currentQuestion == quiz.getTotalQuestions() - 1;
        actionButton.setText(last ? "See Results" : "Next");
    }

    private void nextQuestion() {
        currentQuestion++;

        if (currentQuestion >= quiz.getTotalQuestions()) {
            showResults();
        } else {
            displayQuestion();
        }
    }

    // ------------------------------------------------------------------
    // Result screen
    // ------------------------------------------------------------------
    private JPanel createResultPanel() {

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        resultTitle = centeredLabel("Quiz Completed!", 24, Font.BOLD);
        resultScore = centeredLabel("", 16, Font.PLAIN);
        resultFeedback = centeredLabel("", 22, Font.BOLD);
        resultFeedback.setForeground(BLUE);
        resultBadge = centeredLabel("", 16, Font.BOLD);
        resultPoints = centeredLabel("", 16, Font.PLAIN);
        savedLabel = centeredLabel(" ", 12, Font.ITALIC);

        JLabel boardTitle = centeredLabel("Leaderboard (Top 5)", 15, Font.BOLD);

        leaderboardArea = new JTextArea(6, 20);
        leaderboardArea.setEditable(false);
        leaderboardArea.setFont(new Font("Arial", Font.PLAIN, 13));
        leaderboardArea.setBackground(new Color(245, 247, 250));
        leaderboardArea.setMargin(new Insets(8, 10, 8, 10));
        JScrollPane scroll = new JScrollPane(leaderboardArea);
        scroll.setMaximumSize(new Dimension(320, 130));

        JButton again = new JButton("Try Again");
        JButton home = new JButton("Home");
        styleButton(again);
        styleButton(home);
        again.addActionListener(e -> startQuiz());
        home.addActionListener(e -> goHome());

        p.add(resultTitle);
        p.add(Box.createVerticalStrut(15));
        p.add(resultScore);
        p.add(Box.createVerticalStrut(10));
        p.add(resultFeedback);
        p.add(Box.createVerticalStrut(10));
        p.add(resultBadge);
        p.add(Box.createVerticalStrut(5));
        p.add(resultPoints);
        p.add(Box.createVerticalStrut(5));
        p.add(savedLabel);
        p.add(Box.createVerticalStrut(10));
        p.add(boardTitle);
        p.add(Box.createVerticalStrut(5));
        p.add(scroll);
        p.add(Box.createVerticalStrut(15));
        p.add(again);
        p.add(Box.createVerticalStrut(10));
        p.add(home);
        return p;
    }

    private void showResults() {

        timer.stop();

        int score = quiz.getScore();
        int total = quiz.getTotalQuestions();
        double percentage = quiz.calculatePercentage();

        // Save the REAL result (no hardcoded scores)
        boolean saved = ScoreManager.saveScore(
            username, score, total, percentage, quiz.getPoints());

        resultScore.setText(String.format("Correct: %d / %d  (%.1f%%)",
            score, total, percentage));
        resultFeedback.setText(quiz.getFeedback(percentage));

        String badge = quiz.getBadge(percentage);
        resultBadge.setText(badge.isEmpty() ? " " : "Badge: " + badge);
        resultPoints.setText("Points earned: " + quiz.getPoints());
        savedLabel.setText(saved ? "Score saved to " + ScoreManager.FILE_NAME
                                 : "Could not save score!");
        leaderboardArea.setText(ScoreManager.getLeaderboardText(5));
        leaderboardArea.setCaretPosition(0);

        refreshBest();
        cards.show(cardPanel, RESULT);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
    private void goHome() {
        timer.stop();
        if (onHome != null) {
            onHome.run();
        }
    }

    private JLabel centeredLabel(String text, int size, int style) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", style, size));
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    // Stop "<", ">" in code questions being read as HTML tags; keep new lines
    private String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\n", "<br>");
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(320, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}
