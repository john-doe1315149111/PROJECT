package PROJECT;
import java.util.ArrayList;
public class Course {
    private String title;
    private ArrayList<Lesson> lessons = new ArrayList<>();

    public Course(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public ArrayList<Lesson> getLessons() {
        return lessons;
    }
}

/*
Another simple class represents a Course in LMS and the course has a title and contains multiple lessons.
Like the title and lesson list are private to protect the data (which is encapsulation) and as well as the constructor 
it sets the course title. Getter methods allow other classes to read the data safely and also addLesson method is 
used to add lessons to the course.
*/