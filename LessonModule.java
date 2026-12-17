//Create by Veronica Lydia 
//test by FATIN FITYAH BINTI KAMAROL 83850
public class LessonModule {

    private String[] lessonTitles = {
        "Introduction to Java",
        "Java Syntax",
        "Java Output",
        "Java Variables",
        "Java Data Types",
        "Java Operators",
        "Java If Else",
        "Java Switch",
        "Java Loops",
        "Java Methods"
    };

    private String[] lessonContents = {

        "INTRODUCTION TO JAVA\n\n" +
        "Java is a popular programming language used to develop " +
        "desktop applications, mobile applications and web systems.\n\n" +
        "Java is an object-oriented programming language.\n\n" +
        "Example:\n\n" +
        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        System.out.println(\"Hello World\");\n" +
        "    }\n" +
        "}",

        "JAVA SYNTAX\n\n" +
        "Java syntax refers to the rules used when writing Java programs.\n\n" +
        "Every Java application requires a class and a main method " +
        "as its program entry point.\n\n" +
        "Example:\n\n" +
        "public class Main {\n" +
        "    public static void main(String[] args) {\n" +
        "        System.out.println(\"Welcome to Java\");\n" +
        "    }\n" +
        "}",

        "JAVA OUTPUT\n\n" +
        "Java uses System.out.println() and System.out.print() " +
        "to display output.\n\n" +
        "println() displays output followed by a new line.\n\n" +
        "Example:\n\n" +
        "System.out.println(\"Hello\");\n" +
        "System.out.print(\"Java Learning\");",

        "JAVA VARIABLES\n\n" +
        "Variables are containers used to store data.\n\n" +
        "A variable must have a data type and a name.\n\n" +
        "Example:\n\n" +
        "int age = 20;\n" +
        "String name = \"Alex\";\n" +
        "double price = 25.50;\n\n" +
        "System.out.println(name);\n" +
        "System.out.println(age);",

        "JAVA DATA TYPES\n\n" +
        "Java has different data types to store different values.\n\n" +
        "Common data types include:\n\n" +
        "int - Whole numbers\n" +
        "double - Decimal numbers\n" +
        "char - Single characters\n" +
        "boolean - True or false values\n" +
        "String - Text\n\n" +
        "Example:\n\n" +
        "int number = 10;\n" +
        "double height = 1.75;\n" +
        "char grade = 'A';\n" +
        "boolean isStudent = true;\n" +
        "String name = \"John\";",

        "JAVA OPERATORS\n\n" +
        "Operators are used to perform operations on variables and values.\n\n" +
        "Arithmetic operators:\n" +
        "+ Addition\n" +
        "- Subtraction\n" +
        "* Multiplication\n" +
        "/ Division\n" +
        "% Modulus\n\n" +
        "Example:\n\n" +
        "int a = 10;\n" +
        "int b = 5;\n\n" +
        "System.out.println(a + b);\n" +
        "System.out.println(a * b);",

        "JAVA IF ELSE\n\n" +
        "The if statement allows a program to make decisions.\n\n" +
        "The else statement runs when the if condition is false.\n\n" +
        "Example:\n\n" +
        "int age = 18;\n\n" +
        "if (age >= 18) {\n" +
        "    System.out.println(\"Adult\");\n" +
        "} else {\n" +
        "    System.out.println(\"Minor\");\n" +
        "}",

        "JAVA SWITCH\n\n" +
        "The switch statement selects one option from multiple choices.\n\n" +
        "Example:\n\n" +
        "int day = 1;\n\n" +
        "switch (day) {\n" +
        "    case 1:\n" +
        "        System.out.println(\"Monday\");\n" +
        "        break;\n" +
        "    case 2:\n" +
        "        System.out.println(\"Tuesday\");\n" +
        "        break;\n" +
        "    default:\n" +
        "        System.out.println(\"Invalid day\");\n" +
        "}",

        "JAVA LOOPS\n\n" +
        "Loops are used to execute a block of code repeatedly.\n\n" +
        "Common loops include for, while and do-while.\n\n" +
        "Example:\n\n" +
        "for (int i = 1; i <= 5; i++) {\n" +
        "    System.out.println(i);\n" +
        "}",

        "JAVA METHODS\n\n" +
        "A method is a block of code that performs a specific task.\n\n" +
        "Methods help organise and reuse code.\n\n" +
        "Example:\n\n" +
        "public static void greet() {\n" +
        "    System.out.println(\"Hello Student\");\n" +
        "}\n\n" +
        "public static void main(String[] args) {\n" +
        "    greet();\n" +
        "}"
    };

    public int getTotalLessons() {
        return lessonTitles.length;
    }

    public String getLessonTitle(int number) {
        return lessonTitles[number];
    }

    public String getLessonContent(int number) {
        return lessonContents[number];
    }

    public String getTutorialUrl(int number) {

        String[] urls = {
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

        return urls[number];
    }

    public String getVideoUrl() {
        return "https://www.w3schools.com/java/java_videos.asp";
    }
}
