
public interface Gradable {

    // Calculate quiz score percentage
    double calculatePercentage(int score, int totalQuestions);

    // Display feedback based on the percentage
    String getFeedback(double percentage);
}
