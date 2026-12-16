//Created by: VERONICA LYDIA ANAK SANDIN 101275
// Tested by: FATIN FITYAH BINTI KAMAROL 83850

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create application window
            JFrame frame = new JFrame("Java Learning App");
            frame.setSize(400, 700);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Create screen navigation
            CardLayout cards = new CardLayout();
            JPanel root = new JPanel(cards);

            // Student username
            String testUser = "STUDENT";

            // Create application screens
            MainMenu menu = new MainMenu(testUser);
            LearningModule lessons = new LearningModule();
            QuizPanel quizPanel = new QuizPanel();

            // --------------------------------
            // MAIN MENU ACTIONS
            // --------------------------------

            // Open Learning Module
            menu.setOnLearnClick(() -> {
                cards.show(root, "LEARN");
            });

            // Open Quiz Panel
            menu.setOnQuizClick(() -> {
                cards.show(root, "QUIZ");
            });

            // Open Leaderboard
            menu.setOnLeaderboardClick(() -> {
                JOptionPane.showMessageDialog(
                    frame,
                    "Leaderboard coming soon!"
                );
            });

            // Logout
            menu.setOnLogoutClick(() -> {
                int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to exit?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Goodbye, " + testUser + "!"
                    );

                    System.exit(0);
                }
            });

            // --------------------------------
            // LEARNING MODULE ACTIONS
            // --------------------------------

            // Return to Main Menu
            lessons.setOnHome(() -> {
                cards.show(root, "MENU");
            });

            // Finish lessons and open Quiz
            lessons.setOnStartQuiz(() -> {
                cards.show(root, "QUIZ");
            });

            // --------------------------------
            // QUIZ PANEL ACTIONS
            // --------------------------------

            // Return to Main Menu
            quizPanel.setOnHome(() -> {
                cards.show(root, "MENU");
            });

            // --------------------------------
            // ADD APPLICATION SCREENS
            // --------------------------------

            root.add(menu, "MENU");
            root.add(lessons, "LEARN");
            root.add(quizPanel, "QUIZ");

            // Display Main Menu first
            cards.show(root, "MENU");

            // Display application
            frame.add(root);
            frame.setVisible(true);

        });
    }
}
