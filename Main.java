//Created by: VERONICA LYDIA ANAK SANDIN 101275
// Tested by: 

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1. Create the single smartphone-sized window
            JFrame frame = new JFrame("HTML Learning App");
            frame.setSize(400, 700);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // 2. Create CardLayout
            CardLayout cards = new CardLayout();
            JPanel root = new JPanel(cards);

            // 3. Create the panels
            String testUser = "STUDENT"; 
            MainMenu menu = new MainMenu(testUser); 
            LearningModule lessons = new LearningModule(); 
            
            // 4. Wire up the Menu buttons
            menu.setOnLearnClick(() -> cards.show(root, "LEARN"));
            menu.setOnQuizClick(() -> JOptionPane.showMessageDialog(frame, "Quiz coming soon!"));
            menu.setOnLeaderboardClick(() -> JOptionPane.showMessageDialog(frame, "Leaderboard coming soon!"));
            menu.setOnLogoutClick(() -> {
                JOptionPane.showMessageDialog(frame, "Goodbye, " + testUser + "!");
                System.exit(0);
            });

            // Wire up the Learning Module back button
            lessons.setOnHome(() -> cards.show(root, "MENU"));

            // 5. Add screens to the layout
            root.add(menu, "MENU");
            root.add(lessons, "LEARN");
            
            // 6. Show the menu first
            cards.show(root, "MENU");

            frame.add(root);
            frame.setVisible(true);
        });
    }
}