//Creator by VERONICA LYDIA ANAK SANDIN 101275
//Tester by
 


import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.awt.Desktop;

public class LearningModule extends JPanel {

    private int currentLesson = 0;

    private JLabel titleLabel;
    private JTextArea contentArea;
    private JTextArea codeArea;

    private JButton previousButton;
    private JButton nextButton;

    private Runnable onHome;
    private Runnable onStartQuiz;

    // Lesson titles
    private String[] lessonTitles = {
        "Lesson 1: Introduction to Java",
        "Lesson 2: Java Syntax",
        "Lesson 3: Java Output",
        "Lesson 4: Java Variables",
        "Lesson 5: Java Data Types",
        "Lesson 6: Java Operators",
        "Lesson 7: Java If Else",
        "Lesson 8: Java Switch",
        "Lesson 9: Java Loops",
        "Lesson 10: Java Methods"
    };

    // Lesson explanations
    private String[] lessonContents = {
        "Java is a popular programming language used to develop desktop, web and mobile applications.\n\nJava is object-oriented and platform independent.\n\nIn this course, you will learn the basic concepts of Java programming.",

        "Java programs follow a specific structure.\n\nA Java program is written inside a class. The main() method is where program execution begins.\n\nJava statements usually end with a semicolon (;).",

        "Java output is used to display information on the screen.\n\nSystem.out.println() displays text and moves to a new line.\n\nSystem.out.print() displays text without moving to a new line.",

        "Variables are containers used to store data.\n\nEach variable has a name and a data type.\n\nYou can assign values to variables and use them in your program.",

        "Java provides different data types to store different kinds of information.\n\nint stores whole numbers.\ndouble stores decimal numbers.\nchar stores a single character.\nboolean stores true or false.\nString stores text.",

        "Operators are used to perform operations on variables and values.\n\nArithmetic operators include +, -, * and /.\n\nComparison operators compare two values.\n\nLogical operators include &&, || and !.",

        "The if-else statement allows a program to make decisions.\n\nThe if block runs when a condition is true.\n\nThe else block runs when the condition is false.",

        "The switch statement selects one block of code from several choices.\n\nEach case represents a possible value.\n\nThe break statement stops execution from continuing into the next case.",

        "Loops are used to repeat a block of code.\n\nA for loop is useful when the number of repetitions is known.\n\nA while loop repeats while a condition is true.\n\nA do-while loop runs at least once.",

        "Methods are blocks of code that perform specific tasks.\n\nMethods help organise programs and avoid repeating code.\n\nA method can receive parameters and return a value."
    };

    // Java code examples
    private String[] lessonCodes = {
        "// My first Java program\npublic class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello Java!\");\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        // Java statements go here\n        System.out.println(\"Welcome!\");\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello World\");\n        System.out.print(\"Welcome to Java\");\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        String name = \"Ali\";\n        int age = 20;\n\n        System.out.println(name);\n        System.out.println(age);\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        int age = 20;\n        double price = 12.50;\n        char grade = 'A';\n        boolean passed = true;\n        String name = \"Ali\";\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        int a = 10;\n        int b = 5;\n\n        System.out.println(a + b);\n        System.out.println(a - b);\n        System.out.println(a * b);\n        System.out.println(a / b);\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        int age = 20;\n\n        if (age >= 18) {\n            System.out.println(\"Adult\");\n        } else {\n            System.out.println(\"Minor\");\n        }\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        int day = 2;\n\n        switch (day) {\n            case 1:\n                System.out.println(\"Monday\");\n                break;\n            case 2:\n                System.out.println(\"Tuesday\");\n                break;\n            default:\n                System.out.println(\"Other day\");\n        }\n    }\n}",

        "public class Main {\n    public static void main(String[] args) {\n        for (int i = 1; i <= 5; i++) {\n            System.out.println(i);\n        }\n    }\n}",

        "public class Main {\n    static void greet() {\n        System.out.println(\"Hello Java!\");\n    }\n\n    public static void main(String[] args) {\n        greet();\n    }\n}"
    };

    // W3Schools learning pages
    private String[] lessonUrls = {
        "https://www.w3schools.com/java/java_intro.asp",
        "https://www.w3schools.com/java/java_syntax.asp",
        "https://www.w3schools.com/java/java_output.asp",
        "https://www.w3schools.com/java/java_variables.asp",
        "https://www.w3schools.com/java/java_data_types.asp",
        "https://www.w3schools.com/java/java_operators.asp",
        "https://www.w3schools.com/java/java_conditions.asp",
        "https://www.w3schools.com/java/java_switch.asp",
        "https://www.w3schools.com/java/java_while_loop.asp",
        "https://www.w3schools.com/java/java_methods.asp"
    };

    // W3Schools video links
    // Null means no dedicated video was identified
    private String[] videoUrls = {
        "https://www.youtube.com/watch?v=t54pgbVy6t0",
        "https://www.youtube.com/watch?v=VR9IZcPOijY",
        "https://www.youtube.com/watch?v=BP3d7meXCmc",
        "https://www.youtube.com/watch?v=YF59k3gZeb4",
        "https://www.youtube.com/watch?v=D3DqJrlckbs",
        "https://www.youtube.com/watch?v=RbjB3SIaabM",
        null,
        null,
        null,
        null
    };

    public LearningModule() {

        setLayout(new BorderLayout(12, 12));

        setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        setBackground(Color.WHITE);

        // =================================
        // TOP PANEL
        // =================================

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Color.WHITE);

        JButton homeButton = new JButton("Home");

        homeButton.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        homeButton.addActionListener(e -> {
            if (onHome != null) {
                onHome.run();
            }
        });

        titleLabel = new JLabel("", SwingConstants.CENTER);

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        topPanel.add(homeButton, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);

        // =================================
        // LESSON CONTENT
        // =================================

        contentArea = new JTextArea();

        contentArea.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setEditable(false);
        contentArea.setBackground(Color.WHITE);
        contentArea.setMargin(new Insets(10, 10, 10, 10));

        // =================================
        // CODE EXAMPLE
        // =================================

        codeArea = new JTextArea();

        codeArea.setFont(
            new Font("Monospaced", Font.PLAIN, 13)
        );

        codeArea.setBackground(
            new Color(240, 240, 240)
        );

        codeArea.setEditable(false);
        codeArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane contentScroll = new JScrollPane(contentArea);

        JScrollPane codeScroll = new JScrollPane(codeArea);

        codeScroll.setPreferredSize(
            new Dimension(350, 220)
        );

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));

        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(
            new JLabel("Lesson Explanation"),
            BorderLayout.NORTH
        );

        centerPanel.add(contentScroll, BorderLayout.CENTER);

        JPanel codePanel = new JPanel(new BorderLayout(5, 5));

        codePanel.setBackground(Color.WHITE);

        JLabel codeTitle = new JLabel("Java Code Example");

        codeTitle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        codePanel.add(codeTitle, BorderLayout.NORTH);
        codePanel.add(codeScroll, BorderLayout.CENTER);

        centerPanel.add(codePanel, BorderLayout.SOUTH);

        // =================================
        // LEARNING RESOURCES
        // =================================

        JPanel resourcePanel = new JPanel(
            new GridLayout(1, 2, 12, 0)
        );

        resourcePanel.setBackground(Color.WHITE);

        JButton learnMoreButton = new JButton("Read Tutorial");

        JButton videoButton = new JButton("Watch Video");

        learnMoreButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        videoButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        learnMoreButton.setBackground(
            new Color(52, 120, 220)
        );

        learnMoreButton.setForeground(Color.WHITE);

        videoButton.setBackground(
            new Color(40, 160, 90)
        );

        videoButton.setForeground(Color.WHITE);

        learnMoreButton.setFocusPainted(false);
        videoButton.setFocusPainted(false);

        learnMoreButton.addActionListener(e -> {
            openWebsite(lessonUrls[currentLesson]);
        });

        videoButton.addActionListener(e -> {

            if (videoUrls[currentLesson] != null) {

                openWebsite(videoUrls[currentLesson]);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Video is currently unavailable for this lesson.",
                    "Video Unavailable",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        resourcePanel.add(learnMoreButton);
        resourcePanel.add(videoButton);

        // Resource heading
        JLabel resourceTitle = new JLabel(
            "Additional Learning Resources"
        );

        resourceTitle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JPanel resourceContainer = new JPanel(
            new BorderLayout(5, 8)
        );

        resourceContainer.setBackground(Color.WHITE);

        resourceContainer.add(
            resourceTitle,
            BorderLayout.NORTH
        );

        resourceContainer.add(
            resourcePanel,
            BorderLayout.CENTER
        );

        // =================================
        // NAVIGATION BUTTONS
        // =================================

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 2, 12, 0)
        );

        buttonPanel.setBackground(Color.WHITE);

        previousButton = new JButton("<< Previous Lesson");

        nextButton = new JButton("Next Lesson >>");

        previousButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        nextButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        previousButton.setBackground(
            new Color(230, 230, 230)
        );

        nextButton.setBackground(
            new Color(52, 120, 220)
        );

        nextButton.setForeground(Color.WHITE);

        previousButton.setFocusPainted(false);
        nextButton.setFocusPainted(false);

        previousButton.addActionListener(e -> {

            if (currentLesson > 0) {

                currentLesson--;

                updateLesson();
            }
        });

        nextButton.addActionListener(e -> {

            if (currentLesson < lessonTitles.length - 1) {

                currentLesson++;

                updateLesson();

            } else {

                if (onStartQuiz != null) {
                    onStartQuiz.run();
                }
            }
        });

        buttonPanel.add(previousButton);
        buttonPanel.add(nextButton);

        // =================================
        // BOTTOM PANEL
        // =================================

        JPanel bottomPanel = new JPanel(
            new BorderLayout(5, 12)
        );

        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.add(
            resourceContainer,
            BorderLayout.NORTH
        );

        bottomPanel.add(
            buttonPanel,
            BorderLayout.SOUTH
        );

        // =================================
        // ADD PANELS
        // =================================

        add(topPanel, BorderLayout.NORTH);

        add(centerPanel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        updateLesson();
    }

    // =================================
    // UPDATE LESSON
    // =================================

    private void updateLesson() {

        titleLabel.setText(
            lessonTitles[currentLesson] +
            " (" + (currentLesson + 1) + "/10)"
        );

        contentArea.setText(
            lessonContents[currentLesson]
        );

        codeArea.setText(
            lessonCodes[currentLesson]
        );

        // Return text area to the top
        contentArea.setCaretPosition(0);
        codeArea.setCaretPosition(0);

        // Previous button
        previousButton.setEnabled(
            currentLesson > 0
        );

        // Next button
        if (currentLesson == lessonTitles.length - 1) {

            nextButton.setText("Finish & Start Quiz");

        } else {

            nextButton.setText("Next Lesson >>");
        }
    }

    // =================================
    // OPEN WEBSITE
    // =================================

    private void openWebsite(String url) {

        try {

            if (Desktop.isDesktopSupported()) {

                Desktop.getDesktop().browse(
                    new URI(url)
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Browser is not supported on this device."
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to open website."
            );
        }
    }

    // =================================
    // HOME CALLBACK
    // =================================

    public void setOnHome(Runnable action) {

        onHome = action;
    }

    // =================================
    // QUIZ CALLBACK
    // =================================

    public void setOnStartQuiz(Runnable action) {

        onStartQuiz = action;
    }
}
