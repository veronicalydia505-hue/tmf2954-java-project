/**
 * Creator by VERONICA LYDIA ANAK SANDIN 101275
 * Tester by
 */
public class Lesson {
    private String title;
    private String imageFile;
    private String text;
    private String code;
    private String[] keyPoints;
    private String url;       
    private String videoUrl;  

    // Updated Constructor to include videoUrl
    public Lesson(String title, String imageFile, String text, String code, String url, String videoUrl, String... keyPoints) {
        this.title = title;
        this.imageFile = imageFile;
        this.text = text;
        this.code = code;
        this.url = url;
        this.videoUrl = videoUrl;
        this.keyPoints = keyPoints;
    }

    public String getTitle() { return title; }
    public String getImageFile() { return imageFile; }
    public String getText() { return text; }
    public String getCode() { return code; }
    public String[] getKeyPoints() { return keyPoints; }
    public String getUrl() { return url; }
    public String getVideoUrl() { return videoUrl; }
}