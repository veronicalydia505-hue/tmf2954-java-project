//Created by: FATIN FITYAH BINTI KAMAROL 83850
//Tested by:Veronica

public class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String questionText,
                             String correctAnswer) {

        super(questionText, correctAnswer);
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        return userAnswer != null
            && correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
