//Created by: FATIN FITYAH BINTI KAMAROL 83850
//Tested by:VERONICA 

// Java interface (NOT a GUI) - anything that can be graded implements this.
public interface Gradable {

    // Calculate quiz score percentage
    double calculatePercentage(int score, int totalQuestions);

    // Message shown for a percentage (see score table in the project brief)
    String getFeedback(double percentage);

    // Badge earned for a percentage ("" if no badge)
    String getBadge(double percentage);
}
