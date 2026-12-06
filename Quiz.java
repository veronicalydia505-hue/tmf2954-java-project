
import java.util.ArrayList;

public class Quiz implements Gradable {

    private ArrayList<Question> questions;
    private int score;

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
    }

    // Add a question into the quiz
    public void addQuestion(Question question) {
        questions.add(question);
    }

    // Get total number of questions
    public int getTotalQuestions() {
        return questions.size();
    }
	
	// Get a question using its index
	public Question getQuestion(int index) {
   	 return questions.get(index);
}

    // Get current score
    public int getScore() {
        return score;
    }

    // Check user's answer
    public boolean submitAnswer(int questionIndex, String userAnswer) {

        if (questionIndex < 0 || questionIndex >= questions.size()) {
            return false;
        }

        boolean correct = questions.get(questionIndex).checkAnswer(userAnswer);

        if (correct) {
            score++;
        }

        return correct;
    }

    // Calculate percentage
    @Override
    public double calculatePercentage(int score, int totalQuestions) {

        if (totalQuestions == 0) {
            return 0.0;
        }

        return (double) score / totalQuestions * 100;
    }

    // Give motivational feedback
    @Override
    public String getFeedback(double percentage) {

        if (percentage >= 80) {
            return "Excellent! You are doing great!";
        } else if (percentage >= 50) {
            return "Good effort! Keep practising!";
        } else {
            return "Don't give up! Keep learning Java!";
        }
    }

    // Reset quiz score
    public void resetQuiz() {
        score = 0;
    }
}
