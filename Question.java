//Created by:FATIN FITYAH BINTI KAMAROL 83850
//Tested by:VERONICA 

// Abstract parent class of every question type (ABSTRACTION + INHERITANCE)
public abstract class Question {

    protected String questionText;
    protected String correctAnswer;

    public Question(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    // Text shown to the user after answering. Child classes may OVERRIDE it.
    public String getCorrectAnswerText() {
        return correctAnswer;
    }

    // Each child class decides how its answer is checked (OVERRIDING)
    public abstract boolean checkAnswer(String userAnswer);
}
