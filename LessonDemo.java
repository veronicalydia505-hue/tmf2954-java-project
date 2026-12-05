//Creator by VERONICA LYDIA ANAK SANDIN 101275
//Tester by
 

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
public class LessonDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Learning Module");
            LearningModule lessons = new LearningModule();

            lessons.setOnHome(() ->
                    JOptionPane.showMessageDialog(frame, "Home clicked. Later: open the Home screen."));
            lessons.setOnStartQuiz(() ->
                    JOptionPane.showMessageDialog(frame, "Start Quiz clicked. Later: open the Quiz screen."));

            frame.add(lessons);
            frame.setSize(360, 640);                 // phone size
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
