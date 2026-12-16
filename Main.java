//Created by: VERONICA LYDIA ANAK SANDIN 101275
// Tested by: FATIN FITYAH BINTI KAMAROL 83850

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Java Learning App");
            frame.setSize(400, 700);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            CardLayout cards = new CardLayout();
            JPanel root = new JPanel(cards);

            MainMenu menu = new MainMenu();
            LearningModule lessons = new LearningModule();
            QuizPanel quiz = new QuizPanel();

            root.add(menu, "MENU");
            root.add(lessons, "LESSON");
            root.add(quiz, "QUIZ");

            menu.setOnLearnClick(() -> cards.show(root, "LESSON"));
            menu.setOnQuizClick(() -> cards.show(root, "QUIZ"));

            lessons.setOnHome(() -> cards.show(root, "MENU"));
            lessons.setOnStartQuiz(() -> {
                quiz.resetQuiz();
                cards.show(root, "QUIZ");
            });

            quiz.setOnHome(() -> cards.show(root, "MENU"));

            frame.add(root);
            frame.setVisible(true);
        });
    }
}
