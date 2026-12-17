//Created by: FATIN FITYAH BINTI KAMAROL 83850
//Tested by: Veronica 

import javax.swing.*;

// Window that holds the quiz. Same size as the other screens (phone-like).
public class QuizGUI extends JFrame {

    public QuizGUI(String username) {

        setTitle("Java Learning App - Quiz");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        QuizPanel panel = new QuizPanel(username);

        // "Back to Homepage" button inside the quiz
        panel.setOnHome(() -> {
            new HomeGUI(username).setVisible(true);
            dispose();
        });

        add(panel);
    }
}
