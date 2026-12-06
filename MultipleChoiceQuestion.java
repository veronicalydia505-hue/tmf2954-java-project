
public class MultipleChoiceQuestion extends Question {

    private String[] options;

    public MultipleChoiceQuestion(String questionText,
                                  String correctAnswer,
                                  String[] options) {

        super(questionText, correctAnswer);
        this.options = options;
    }

    public String[] getOptions() {
        return options;
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }
}
