//Create by Veronica Lydia 
//test by FATIN FITYAH BINTI KAMAROL 83850
public class EducationModule {

    private String[] topicTitles = {
        "What is Java?",
        "Features of Java",
        "Uses of Java",
        "Benefits of Learning Java"
    };

    private String[] topicContents = {

        "WHAT IS JAVA?\n\n" +
        "Java is a high-level, object-oriented programming language.\n\n" +
        "It was developed by Sun Microsystems and is now maintained " +
        "by Oracle.\n\n" +
        "Java programs can run on different operating systems " +
        "using the Java Virtual Machine (JVM).",

        "FEATURES OF JAVA\n\n" +
        "1. Object-Oriented\n" +
        "Java uses classes and objects to organise programs.\n\n" +
        "2. Platform Independent\n" +
        "Java programs can run on different platforms with a JVM.\n\n" +
        "3. Secure\n" +
        "Java provides security features for application development.\n\n" +
        "4. Robust\n" +
        "Java supports exception handling and memory management.\n\n" +
        "5. Multithreading\n" +
        "Java can execute multiple tasks at the same time.",

        "USES OF JAVA\n\n" +
        "Java is used in many areas of technology.\n\n" +
        "1. Desktop Applications\n" +
        "2. Android Applications\n" +
        "3. Web Applications\n" +
        "4. Enterprise Systems\n" +
        "5. Banking Applications\n" +
        "6. Server-side Development\n\n" +
        "Java is suitable for developing large-scale applications.",

        "BENEFITS OF LEARNING JAVA\n\n" +
        "1. Easy to Learn\n" +
        "Java has a structured syntax that helps beginners understand programming.\n\n" +
        "2. High Demand\n" +
        "Java is used in many industries.\n\n" +
        "3. Career Opportunities\n" +
        "Java knowledge can support careers in software development.\n\n" +
        "4. Strong Community\n" +
        "Many learning resources and programming communities are available."
    };

    public int getTotalTopics() {
        return topicTitles.length;
    }

    public String getTopicTitle(int number) {
        return topicTitles[number];
    }

    public String getTopicContent(int number) {
        return topicContents[number];
    }

    public String getEducationUrl() {
        return "https://www.w3schools.com/java/";
    }
}
