# TMF 2954 Java Project - Java Learning App

Desktop app (Swing, 400x600) that teaches Java: lessons, quiz and rewards.

## Run (outside the IDE)
```
javac *.java
java Main
```

## Quiz module
- 22 questions, 3 types: multiple choice, true/false, fill in the blank
- 30-second timer per question (time up = wrong)
- Points (10 per correct + 5 fast bonus), Gold/Silver/Bronze Star badges
- Score messages: 80-100 Outstanding!, 60-79 That's good!, 40-59 Good try!, 20-39 You can do better!, 0-19 Don't give up!
- Every result is saved to `scores.txt`; leaderboard is read back from it

| File | Role |
|---|---|
| `Gradable` | interface (percentage, feedback, badge) |
| `Question` | abstract parent class |
| `MultipleChoiceQuestion`, `TrueFalseQuestion`, `FillInTheBlankQuestion` | child classes (override `checkAnswer`) |
| `Quiz` | question list, score, points (overloads `addPoints`, `submitAnswer`, `calculatePercentage`) |
| `ScoreManager` | saves/reads `scores.txt`, leaderboard |
| `QuizPanel` / `QuizGUI` | quiz screens / window |
