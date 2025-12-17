package PROJECT;
public class Lesson {
    private String title;
    private String content;

    public Lesson(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}

/*
Next class is a Lesson a lesson belongs to a course and contain a title and content. The variables are 
private to keep the data safe same as the course (encapsulation) and constructor is used where to set the lesson title and content
to make the Getter methods allow other classes to read the lesson details.
*/
