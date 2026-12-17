//Created by:FATIN FITYAH BINTI KAMAROL 83850
//Tested by:VERONICA 

public class MultipleChoiceQuestion extends Question {

    private String[] options;   // each option starts with "A. ", "B. " ...

    public MultipleChoiceQuestion(String questionText,
                                  String correctAnswer,
                                  String[] options) {

        super(questionText, correctAnswer);
        this.options = options;
    }

    public String[] getOptions() {
        return options;
    }

    // userAnswer is the option letter, e.g. "B"
    @Override
    public boolean checkAnswer(String userAnswer) {
        return userAnswer != null
            && correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }

    // Show the full option text instead of just the letter
    @Override
    public String getCorrectAnswerText() {
        for (String option : options) {
            if (option.toUpperCase().startsWith(correctAnswer.toUpperCase())) {
                return option;
            }
        }
        return correctAnswer;
    }
}
