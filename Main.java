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

            String testUser = "STUDENT";

            MainMenu menu = new MainMenu(testUser);
            LearningModule lessons = new LearningModule();
            QuizPanel quizPanel = new QuizPanel();

            // Menu button actions
            menu.setOnLearnClick(() -> cards.show(root, "LEARN"));

            menu.setOnQuizClick(() -> cards.show(root, "QUIZ"));

            menu.setOnLeaderboardClick(() ->
                JOptionPane.showMessageDialog(
                    frame, "Leaderboard coming soon!"
                )
            );

            menu.setOnLogoutClick(() -> {
                JOptionPane.showMessageDialog(
                    frame, "Goodbye, " + testUser + "!"
                );
                System.exit(0);
            });

            // Back buttons
            lessons.setOnHome(() -> cards.show(root, "MENU"));
            quizPanel.setOnHome(() -> cards.show(root, "MENU"));

            // Add screens
            root.add(menu, "MENU");
            root.add(lessons, "LEARN");
            root.add(quizPanel, "QUIZ");

            cards.show(root, "MENU");

            frame.add(root);
            frame.setVisible(true);
        });
    }
}
