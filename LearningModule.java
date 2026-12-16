//Creator by VERONICA LYDIA ANAK SANDIN 101275
//Tester by

import javax.swing.*;
import java.awt.*;
import java.net.URI;

public class LearningModule extends JPanel {

    private int currentLesson = 0;

    private Runnable onHome;
    private Runnable onStartQuiz;

    private JLabel titleLabel;
    private JTextArea contentArea;
    private JTextArea codeArea;

    private JButton previousButton;
    private JButton nextButton;
    private JButton videoButton;

    private String[] lessonTitles = {
        "1. Introduction to Java",
        "2. Java Syntax",
        "3. Java Output",
        "4. Java Variables",
        "5. Java Data Types",
        "6. Java Operators",
        "7. Java If Else",
        "8. Java Switch",
        "9. Java Loops",
        "10. Java Methods"
    };

    private String[] lessonContents = {

        "Java is a popular programming language used to develop " +
        "desktop applications, websites and mobile applications.\n\n" +
        "Java is object-oriented and platform independent. " +
        "This means Java programs can run on different operating systems " +
        "using the Java Virtual Machine (JVM).\n\n" +
        "In this lesson, you will learn the basic idea of Java programming.",

        "Java syntax refers to the rules used to write Java programs.\n\n" +
        "Every Java program is written inside a class. " +
        "The main() method is the starting point of a Java application.\n\n" +
        "Most Java statements must end with a semicolon (;). " +
        "Java is also case-sensitive.",

        "Java output is used to display information on the screen.\n\n" +
        "System.out.println() displays text and moves to a new line.\n\n" +
        "System.out.print() displays text without moving to a new line.\n\n" +
        "These statements are useful for showing messages and results.",

        "Variables are containers used to store information in a program.\n\n" +
        "Each variable has a name and a data type.\n\n" +
        "For example, String can store text while int can store whole numbers.\n\n" +
        "A variable can be used again throughout the program.",

        "Java has different data types to store different kinds of information.\n\n" +
        "int stores whole numbers.\n" +
        "double stores decimal numbers.\n" +
        "char stores a single character.\n" +
        "boolean stores true or false.\n" +
        "String stores text.",

        "Operators are symbols used to perform operations on variables and values.\n\n" +
        "Arithmetic operators include +, -, * and /.\n\n" +
        "Comparison operators compare two values.\n\n" +
        "Logical operators include &&, || and !.",

        "The if-else statement is used to make decisions in a Java program.\n\n" +
        "The if block runs when a condition is true.\n\n" +
        "The else block runs when the condition is false.\n\n" +
        "It helps a program choose between different actions.",

        "The switch statement is used to select one action from multiple choices.\n\n" +
        "Each case represents a possible value.\n\n" +
        "The break statement stops the program from continuing to the next case.\n\n" +
        "The default block runs when no case matches.",

        "Loops are used to repeat a block of code multiple times.\n\n" +
        "Java provides for, while and do-while loops.\n\n" +
        "A for loop is commonly used when the number of repetitions is known.\n\n" +
        "A while loop repeats as long as its condition is true.",

        "Methods are reusable blocks of code that perform specific tasks.\n\n" +
        "A method helps organise a program and avoid repeating the same code.\n\n" +
        "Methods can be called whenever they are needed.\n\n" +
        "A method can also receive parameters and return a value."
    };

    private String[] lessonCodes = {

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        System.out.println(\"Hello Java!\");\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        // Java statements go here\n" +
        "        System.out.println(\"Welcome!\");\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        System.out.println(\"Hello World\");\n" +
        "        System.out.print(\"Welcome to Java\");\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        String name = \"Ali\";\n" +
        "        int age = 20;\n\n" +
        "        System.out.println(name);\n" +
        "        System.out.println(age);\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        int age = 20;\n" +
        "        double price = 12.50;\n" +
        "        char grade = 'A';\n" +
        "        boolean passed = true;\n" +
        "        String name = \"Ali\";\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        int a = 10;\n" +
        "        int b = 5;\n\n" +
        "        System.out.println(a + b);\n" +
        "        System.out.println(a - b);\n" +
        "        System.out.println(a * b);\n" +
        "        System.out.println(a / b);\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        int age = 20;\n\n" +
        "        if (age >= 18) {\n" +
        "            System.out.println(\"Adult\");\n" +
        "        } else {\n" +
        "            System.out.println(\"Minor\");\n" +
        "        }\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        int day = 2;\n\n" +
        "        switch (day) {\n" +
        "            case 1:\n" +
        "                System.out.println(\"Monday\");\n" +
        "                break;\n" +
        "            case 2:\n" +
        "                System.out.println(\"Tuesday\");\n" +
        "                break;\n" +
        "            default:\n" +
        "                System.out.println(\"Other day\");\n" +
        "        }\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        for (int i = 1; i <= 5; i++) {\n" +
        "            System.out.println(i);\n" +
        "        }\n" +
        "    }\n" +
        "}",

        "public class Main {\n" +
        "    static void greet() {\n" +
        "        System.out.println(\"Hello Java!\");\n" +
        "    }\n\n" +
        "    public static void main(String[] args) {\n" +
        "        greet();\n" +
        "    }\n" +
        "}"
    };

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

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(Color.WHITE);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JButton homeButton = new JButton("Home");
        titleLabel = new JLabel("", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 17));

        topPanel.add(homeButton, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);

        homeButton.addActionListener(e -> {
            if (onHome != null) {
                onHome.run();
            }
        });

        // Lesson explanation
        contentArea = new JTextArea();
        contentArea.setFont(new Font("Arial", Font.PLAIN, 14));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setEditable(false);
        contentArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane contentScroll = new JScrollPane(contentArea);
        contentScroll.setBorder(
            BorderFactory.createTitledBorder("Lesson Explanation")
        );

        // Java code example
        codeArea = new JTextArea();
        codeArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        codeArea.setBackground(new Color(245, 245, 245));
        codeArea.setLineWrap(false);
        codeArea.setEditable(false);
        codeArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane codeScroll = new JScrollPane(codeArea);
        codeScroll.setBorder(
            BorderFactory.createTitledBorder("Java Code Example")
        );

        // Centre panel
        JPanel centrePanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centrePanel.setBackground(Color.WHITE);
        centrePanel.add(contentScroll);
        centrePanel.add(codeScroll);

        // Resource buttons
        JPanel resourcePanel = new JPanel(new GridLayout(2, 1, 5, 5));
        resourcePanel.setBorder(
            BorderFactory.createTitledBorder("Additional Learning Resources")
        );

        JButton tutorialButton = new JButton("Read Tutorial");
        videoButton = new JButton("Watch Video");

        tutorialButton.setBackground(new Color(40, 100, 200));
        tutorialButton.setForeground(Color.WHITE);

        videoButton.setBackground(new Color(30, 150, 90));
        videoButton.setForeground(Color.WHITE);

        resourcePanel.add(tutorialButton);
        resourcePanel.add(videoButton);

        tutorialButton.addActionListener(e ->
            openWebsite(lessonUrls[currentLesson])
        );

        videoButton.addActionListener(e -> {
            if (videoUrls[currentLesson] == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Video is currently unavailable for this lesson."
                );
            } else {
                openWebsite(videoUrls[currentLesson]);
            }
        });

        // Navigation buttons
        previousButton = new JButton("Previous Lesson");
        nextButton = new JButton("Next Lesson");

        JPanel navigationPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        navigationPanel.add(previousButton);
        navigationPanel.add(nextButton);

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

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 10));
        bottomPanel.add(resourcePanel, BorderLayout.CENTER);
        bottomPanel.add(navigationPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(centrePanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        updateLesson();
    }

    private void updateLesson() {

        titleLabel.setText(lessonTitles[currentLesson]);
        contentArea.setText(lessonContents[currentLesson]);
        codeArea.setText(lessonCodes[currentLesson]);

        contentArea.setCaretPosition(0);
        codeArea.setCaretPosition(0);

        previousButton.setEnabled(currentLesson > 0);

        if (currentLesson == lessonTitles.length - 1) {
            nextButton.setText("Finish & Start Quiz");
        } else {
            nextButton.setText("Next Lesson");
        }

        videoButton.setEnabled(videoUrls[currentLesson] != null);
    }

    private void openWebsite(String url) {

        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Your computer does not support opening websites."
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to open website: " + e.getMessage()
            );
        }
    }

    public void setOnHome(Runnable action) {
        onHome = action;
    }

    public void setOnStartQuiz(Runnable action) {
        onStartQuiz = action;
    }
}

