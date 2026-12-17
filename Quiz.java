//Created by: FATIN FITYAH BINTI KAMAROL 83850
//Tested by:veronica 

import java.util.ArrayList;
import java.util.Collections;

public class Quiz implements Gradable {

    public static final int POINTS_PER_CORRECT = 10;
    public static final int FAST_BONUS = 5;       // answered quickly
    public static final int FAST_SECONDS_LEFT = 20; // 30s timer: 20+ left = fast

    private ArrayList<Question> questions;
    private int score;    // number of correct answers
    private int points;   // gamification points

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
        points = 0;
    }

    // Add a question into the quiz
    public void addQuestion(Question question) {
        questions.add(question);
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getScore() {
        return score;
    }

    public int getPoints() {
        return points;
    }

    // ---- Overloaded: addPoints ----
    public void addPoints(int amount) {
        points += amount;
    }

    public void addPoints(int amount, String reason) {
        points += amount;
        System.out.println("+" + amount + " points (" + reason + ")");
    }

    // ---- Overloaded: submitAnswer ----
    // Basic version: only checks the answer and counts the score
    public boolean submitAnswer(int questionIndex, String userAnswer) {

        if (questionIndex < 0 || questionIndex >= questions.size()) {
            return false;
        }

        boolean correct = questions.get(questionIndex).checkAnswer(userAnswer);

        if (correct) {
            score++;
            addPoints(POINTS_PER_CORRECT);
        }

        return correct;
    }

    // Timer version: also gives a bonus for answering quickly
    public boolean submitAnswer(int questionIndex, String userAnswer,
                                int secondsLeft) {

        boolean correct = submitAnswer(questionIndex, userAnswer);

        if (correct && secondsLeft >= FAST_SECONDS_LEFT) {
            addPoints(FAST_BONUS, "fast answer");
        }

        return correct;
    }

    // ---- Overloaded: calculatePercentage ----
    @Override
    public double calculatePercentage(int score, int totalQuestions) {

        if (totalQuestions == 0) {
            return 0.0;
        }

        return (double) score / totalQuestions * 100;
    }

    // Uses this quiz's own score and total
    public double calculatePercentage() {
        return calculatePercentage(score, questions.size());
    }

    // Score messages from the project brief
    @Override
    public String getFeedback(double percentage) {

        if (percentage >= 80) {
            return "Outstanding!";
        } else if (percentage >= 60) {
            return "That's good!";
        } else if (percentage >= 40) {
            return "Good try!";
        } else if (percentage >= 20) {
            return "You can do better!";
        } else {
            return "Don't give up!";
        }
    }

    @Override
    public String getBadge(double percentage) {

        if (percentage >= 80) {
            return "Gold Star";
        } else if (percentage >= 60) {
            return "Silver Star";
        } else if (percentage >= 40) {
            return "Bronze Star";
        } else {
            return "";
        }
    }

    // Random question order for each attempt
    public void shuffleQuestions() {
        Collections.shuffle(questions);
    }

    // Reset score and points (questions stay)
    public void resetQuiz() {
        score = 0;
        points = 0;
    }
}
