//Created by: Member 2 (Quiz)
//Tested by: VERONICA 

// Third question type. The user types the missing word.
// More than one accepted answer can be written with "|", e.g. "print|println".
public class FillInTheBlankQuestion extends Question {

    public FillInTheBlankQuestion(String questionText,
                                  String correctAnswer) {

        super(questionText, correctAnswer);
    }

    @Override
    public boolean checkAnswer(String userAnswer) {

        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return false;
        }

        for (String accepted : correctAnswer.split("\\|")) {
            if (accepted.trim().equalsIgnoreCase(userAnswer.trim())) {
                return true;
            }
        }
        return false;
    }

    // Show only the first accepted answer
    @Override
    public String getCorrectAnswerText() {
        return correctAnswer.split("\\|")[0].trim();
    }
}
