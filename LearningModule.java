//Creator by VERONICA LYDIA ANAK SANDIN 101275
//Tester by
 

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class LearningModule extends JPanel implements Displayable {

    private final List<Lesson> lessons = new ArrayList<>();
    private int currentPage = 1;

    private final JLabel titleLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel pageLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel imageLabel = new JLabel("", SwingConstants.CENTER);
    private final JEditorPane contentPane = new JEditorPane();
    
    // Navigation Buttons
    private final JButton previousButton = new JButton("Previous");
    private final JButton homeButton = new JButton("Home");
    private final JButton nextButton = new JButton("Next");
    
    // External Link Buttons
    private final JButton learnMoreButton = new JButton("🌐 Learn More");
    private final JButton videoButton = new JButton("🎥 Watch Video");

    private Runnable onHome = () -> { };
    private Runnable onStartQuiz = () -> { };

    public LearningModule() {
        super(new BorderLayout());
        loadLessons();
        buildScreen();
        showPage(1);
    }

    // ------------------------------------------------------------------
    // 1. THE LESSONS
    // ------------------------------------------------------------------
    private void loadLessons() {
        lessons.add(new Lesson(
                "Introduction to HTML",
                "images/lesson1.png",
                "HTML is the standard markup language for creating Web pages. It describes the structure of a Web page and consists of a series of elements. These elements tell the browser how to display the content and label pieces of content such as 'this is a heading', 'this is a paragraph', or 'this is a link'.",
                "<!DOCTYPE html>\n<html>\n<head>\n  <title>Page Title</title>\n</head>\n<body>\n  <h1>My First Heading</h1>\n  <p>My first paragraph.</p>\n</body>\n</html>",
                "https://www.w3schools.com/html/html_intro.asp",
                "https://www.youtube.com/watch?v=it1rTvBcfRg",
                "HTML stands for HyperText Markup Language.",
                "An HTML element is defined by a start tag, content, and an end tag.",
                "Some elements like <br> are empty and have no end tag.",
                "The <body> content is visible in the browser, while <title> shows in the tab."));

        lessons.add(new Lesson(
                "Page Structure",
                "images/lesson2.png",
                "Every HTML page has the same basic skeleton. The doctype line tells the browser that this is an HTML5 page. The html tag wraps everything. The head holds information about the page, such as the title shown on the browser tab. The body holds everything you can see on the page.",
                "<!DOCTYPE html>\n<html>\n<head>\n  <meta charset=\"UTF-8\">\n  <title>My First Page</title>\n</head>\n<body>\n  <p>Hello, World!</p>\n</body>\n</html>",
                "https://www.w3schools.com/html/html_basic.asp",
                "https://www.youtube.com/watch?v=UB1O30fR-EE",
                "head = information about the page.",
                "body = what you see on the page.",
                "title appears on the browser tab."));

        lessons.add(new Lesson(
                "HTML Headings",
                "images/lesson3.png",
                "HTML headings are titles or subtitles that you want to display on a webpage. Search engines use headings to index the structure of your pages, and users often skim pages by reading headings. Use <h1> for main titles, <h2> for section titles, and <h3> to <h6> for sub-sections. Use only one <h1> per page.",
                "<h1>Heading 1</h1>\n<h2>Heading 2</h2>\n<h3>Heading 3</h3>\n<h4>Heading 4</h4>\n<h5>Heading 5</h5>\n<h6>Heading 6</h6>",
                "https://www.w3schools.com/html/html_headings.asp",
                "https://www.youtube.com/watch?v=9gHPpwq6IaY",
                "Use <h1> to <h6> to define headings.",
                "Browsers add white space (margins) around headings.",
                "Do not use headings just to make text BIG or bold.",
                "You can change the size using CSS."));

        lessons.add(new Lesson(
                "Text Formatting",
                "images/lesson4.png",
                "HTML has tags that change how text looks and what it means. The strong tag shows important text in bold. The em tag shows emphasised text in italics. The mark tag highlights text like a highlighter pen. The sub and sup tags make small text below or above the line.",
                "<p>This is <strong>important</strong>.</p>\n<p>This is <em>emphasised</em>.</p>\n<p>This is <mark>highlighted</mark>.</p>\n<p>H<sub>2</sub>O and x<sup>2</sup></p>",
                "https://www.w3schools.com/html/html_formatting.asp",
                "https://www.youtube.com/watch?v=7FqQLqNIEY8&list=PLP9IO4UYNF0VdAajP_5pYG-jG2JRrG72s&index=8",
                "strong = bold, em = italic.",
                "Nested tags must close in the right order.",
                "sub is below the line, sup is above it."));

        lessons.add(new Lesson(
                "Links and Images",
                "images/lesson5.png",
                "Links let visitors move to another page. Use the a tag and put the web address in the href attribute. To show a picture, use the img tag with the src attribute for the file name and the alt attribute for a text description.",
                "<a href=\"https://www.example.com\">Visit Example</a>\n\n<img src=\"cat.jpg\" alt=\"A sleeping cat\">",
                "https://www.w3schools.com/html/html_links.asp",
                "https://www.youtube.com/watch?v=UB1O30fR-EE",
                "href is where the link goes.",
                "src is the picture file.",
                "alt describes the picture in words.",
                "img has no closing tag."));

        lessons.add(new Lesson(
                "Lists",
                "images/lesson6.png",
                "Lists group related items together. Use ul for an unordered list, which shows bullet points. Use ol for an ordered list, which shows numbers. Each item inside either list is written with the li tag.",
                "<ul>\n  <li>Apples</li>\n  <li>Bananas</li>\n</ul>\n\n<ol>\n  <li>Wake up</li>\n  <li>Eat breakfast</li>\n</ol>",
                "https://www.w3schools.com/html/html_lists.asp",
                "https://www.youtube.com/watch?v=-QuK8taGLCs&list=PLP9IO4UYNF0VdAajP_5pYG-jG2JRrG72s&index=15",
                "ul = bullet points.",
                "ol = numbers.",
                "Every item uses li."));

        lessons.add(new Lesson(
                "Tables",
                "images/lesson7.png",
                "A table shows information in rows and columns. The table tag creates the table. The tr tag makes one row. Inside a row, th makes a heading cell, and td makes a normal data cell.",
                "<table border=\"1\">\n  <tr>\n    <th>Name</th>\n    <th>Score</th>\n  </tr>\n  <tr>\n    <td>Aisha</td>\n    <td>90</td>\n  </tr>\n</table>",
                "https://www.w3schools.com/html/html_tables.asp",
                "https://www.youtube.com/watch?v=e62D-aayveY&list=PLP9IO4UYNF0VdAajP_5pYG-jG2JRrG72s&index=14",
                "tr = row.",
                "th = heading cell.",
                "td = data cell."));

        lessons.add(new Lesson(
                "Forms",
                "images/lesson8.png",
                "Forms let visitors type information into your page. The form tag wraps all the form parts. The label tag names a field, and the input tag creates the box where the visitor types.",
                "<form>\n  <label for=\"name\">Name:</label>\n  <input type=\"text\" id=\"name\" name=\"name\">\n  <br>\n  <button type=\"submit\">Send</button>\n</form>",
                "https://www.w3schools.com/html/html_forms.asp",
                "https://www.youtube.com/watch?v=VLeERv_dR6Q&list=PLP9IO4UYNF0VdAajP_5pYG-jG2JRrG72s&index=22",
                "input type=\"text\" makes a text box.",
                "label tells the visitor what to type.",
                "button type=\"submit\" sends the form."));

        lessons.add(new Lesson(
                "Styling Basics (CSS)",
                "images/lesson9.png",
                "HTML decides what is on the page, and CSS decides how it looks. The easiest way to try it is the style attribute, where you write a property, a colon and a value.",
                "<p style=\"color: blue; font-size: 20px;\">Blue text</p>\n\n<h1 style=\"color: white; background-color: green;\">\n  Welcome\n</h1>",
                "https://www.w3schools.com/html/html_css.asp",
                "https://www.youtube.com/watch?v=twdNPJfbj_8&list=PLP9IO4UYNF0VdAajP_5pYG-jG2JRrG72s&index=7",
                "style=\"property: value;\" is the pattern.",
                "color changes text colour.",
                "background-color changes the background."));

        lessons.add(new Lesson(
                "Summary and Next Steps",
                "images/lesson10.png",
                "Well done! You learned how an HTML page is built, with headings, paragraphs, text formatting, links, images, lists, tables, forms and simple styling. These tags are the building blocks of every website. Take the quiz to test yourself.",
                "<!DOCTYPE html>\n<html>\n<head>\n  <title>About Me</title>\n</head>\n<body>\n  <h1>About Me</h1>\n  <p>I am learning <strong>HTML</strong>.</p>\n</body>\n</html>",
                "https://www.w3schools.com/html/default.asp",
                "https://www.youtube.com/watch?v=pQN-pnXPaVg",
                "Practise a little every day.",
                "Edit the examples and refresh your browser.",
                "Take the quiz to test yourself."));
    }

    // ------------------------------------------------------------------
    // 2. BUILD THE SCREEN
    // ------------------------------------------------------------------
    private void buildScreen() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        pageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(titleLabel);
        header.add(pageLabel);
        header.add(Box.createVerticalStrut(6));
        header.add(imageLabel);
        add(header, BorderLayout.NORTH);

        contentPane.setContentType("text/html");
        contentPane.setEditable(false);
        add(new JScrollPane(contentPane), BorderLayout.CENTER);

        // --- NEW: Learn More & Watch Video Buttons ---
        JPanel externalLinksPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        learnMoreButton.setBackground(new Color(4, 170, 109)); // W3Schools Green
        learnMoreButton.setForeground(Color.WHITE);
        learnMoreButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        learnMoreButton.setFocusPainted(false);

        videoButton.setBackground(new Color(220, 53, 69)); // YouTube Red
        videoButton.setForeground(Color.WHITE);
        videoButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        videoButton.setFocusPainted(false);

        externalLinksPanel.add(learnMoreButton);
        externalLinksPanel.add(videoButton);

        // Action Listeners for external links
        learnMoreButton.addActionListener(e -> openLink(lessons.get(currentPage - 1).getUrl()));
        videoButton.addActionListener(e -> openLink(lessons.get(currentPage - 1).getVideoUrl()));

        // Navigation buttons panel
        JPanel navButtons = new JPanel(new GridLayout(1, 3, 6, 0));
        navButtons.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        navButtons.add(previousButton);
        navButtons.add(homeButton);
        navButtons.add(nextButton);

        // Combine bottom panels
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(externalLinksPanel, BorderLayout.NORTH);
        bottomPanel.add(navButtons, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        // Navigation actions
        previousButton.addActionListener(e -> showPage(currentPage - 1));
        homeButton.addActionListener(e -> onHome.run());
        nextButton.addActionListener(e -> {
            if (currentPage == getTotalPages()) {
                onStartQuiz.run();             
            } else {
                showPage(currentPage + 1);
            }
        });
    }

    // Helper method to open links safely
    private void openLink(String url) {
        if (url == null || url.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No link available for this page.");
            return;
        }
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not open web browser.");
        }
    }

    // ------------------------------------------------------------------
    // 3. INTERFACE METHODS & HELPERS
    // ------------------------------------------------------------------
    @Override
    public void showPage(int pageNumber) {
        if (pageNumber < 1 || pageNumber > lessons.size()) {
            return;                            
        }
        currentPage = pageNumber;
        Lesson lesson = lessons.get(pageNumber - 1);

        titleLabel.setText(lesson.getTitle());
        pageLabel.setText("Page " + pageNumber + " of " + getTotalPages());
        showImage(lesson.getImageFile());
        contentPane.setText(buildHtml(lesson));
        contentPane.setCaretPosition(0);       

        previousButton.setEnabled(pageNumber > 1);
        nextButton.setText(pageNumber == lessons.size() ? "Start Quiz" : "Next");
    }

    public void showPage(String title) {
        for (int i = 0; i < lessons.size(); i++) {
            if (lessons.get(i).getTitle().equalsIgnoreCase(title.trim())) {
                showPage(i + 1);
                return;
            }
        }
    }

    @Override
    public int getTotalPages() { return lessons.size(); }

    @Override
    public String getPageTitle(int pageNumber) {
        if (pageNumber < 1 || pageNumber > lessons.size()) return "";
        return lessons.get(pageNumber - 1).getTitle();
    }

    public void setOnHome(Runnable action) { this.onHome = action; }
    public void setOnStartQuiz(Runnable action) { this.onStartQuiz = action; }

    private void showImage(String path) {
        ImageIcon icon = new ImageIcon(path);
        if (!new File(path).exists() || icon.getIconWidth() <= 0) {
            imageLabel.setIcon(null);
            imageLabel.setText("(image not found: " + path + ")");
            return;
        }
        double scale = Math.min(320.0 / icon.getIconWidth(), 130.0 / icon.getIconHeight());
        scale = Math.min(scale, 1.0); 
        int w = (int) (icon.getIconWidth() * scale);
        int h = (int) (icon.getIconHeight() * scale);
        Image smaller = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        imageLabel.setText("");
        imageLabel.setIcon(new ImageIcon(smaller));
    }

    private String buildHtml(Lesson lesson) {
        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family:SansSerif; font-size:11pt; margin:6px'>");
        html.append("<p>").append(escape(lesson.getText())).append("</p>");
        html.append("<pre style='background-color:#EEEEEE; font-family:Monospaced; font-size:10pt'>")
            .append(escape(lesson.getCode())).append("</pre>");
        html.append("<b>Key points</b><ul>");
        for (String point : lesson.getKeyPoints()) {
            html.append("<li>").append(escape(point)).append("</li>");
        }
        html.append("</ul></body></html>");
        return html.toString();
    }

    private String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}