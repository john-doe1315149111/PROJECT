package PROJECT;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/*
These imports are needed to make the LMS work like swing is for the window and buttons, awt is for layouts and colors, 
and arraylist is used to keep track of users and courses in the program.
*/

public class LMS {

    private JFrame frame;
    private JPanel loginPanel, studentPanel, instructorPanel;

    private JTextArea studentCourseArea;
    private JTextArea instructorCourseArea;

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    private final Color BG_MAIN = new Color(245, 246, 250);
    private final Color BG_SIDE = new Color(52, 73, 94);
    private final Color BTN_MAIN = new Color(41, 128, 185);
    private final Color BTN_LOGOUT = new Color(192, 57, 43);
    private final Color TXT_LIGHT = Color.WHITE;
    
/*
The part of these code above shows all the variables used in the LMS class that it includes the main window, panels, text areas,
lists, and color settings for the interface. Like CourseArea where it shows the student and instructor courses and 
ArrayList is the list of users and courses. Then below is the rest of login, student, instructor and etc. panel sections.
*/

    public LMS() {
        users.add(new Student("student", "123"));
        users.add(new Instructor("teacher", "123"));

        Course programming = new Course("Basic Programming");
        programming.addLesson(new Lesson("Variables", "Lesson explains variables in Java."));
        programming.addLesson(new Lesson("Loops", "Lesson explains for-loops and while-loops."));
        courses.add(programming);


        frame = new JFrame("LMS Learning Management System");
        frame.setSize(1200, 800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initLoginPanel();
        initStudentPanel();
        initInstructorPanel();

        frame.add(loginPanel);
        frame.setVisible(true);
    }

    private void initLoginPanel() {
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(BG_MAIN);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        card.setPreferredSize(new Dimension(400, 360));

        JLabel logo = new JLabel("LMS");
        logo.setFont(new Font("Arial", Font.BOLD, 26));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("Username");
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel passLabel = new JLabel("Password");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField userField = createField();
        userField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPasswordField passField = createPasswordField();
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginBtn = styledButton("Login", BTN_MAIN);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(logo);
        card.add(Box.createVerticalStrut(30));
        card.add(userLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(userField);
        card.add(Box.createVerticalStrut(15));
        card.add(passLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(passField);
        card.add(Box.createVerticalStrut(25));
        card.add(loginBtn);

        loginPanel.add(card);

        loginBtn.addActionListener(e -> {
            String u = userField.getText();
            String p = new String(passField.getPassword());

            for (User user : users) {
                if (user.username.equals(u) && user.password.equals(p)) {
                    switchPanel(user instanceof Student ? studentPanel : instructorPanel);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Invalid Credentials!");
        });
    }

/*
The code above will createsw a login panel then it makes a white box in the center with the LMS title, username and password labels,
input fields, and a login button all the items are will stacked vertically with spaces between in them. When the login button is clicked,
it checks the username and password against the list of user. If it matches a student or instructor it will be switches to the correct dashboard.
If the login info is wrong, it shows a message saying "Invalid Credentials!".
*/


    private void initStudentPanel() {
        studentPanel = createDashboard("Student Dashboard");

        JPanel left = createSidePanel();
        JButton view = styledButton("View Courses", BTN_MAIN);
        JButton logout = styledButton("Logout", BTN_LOGOUT);

        left.add(view);
        left.add(logout);

        studentCourseArea = createTextArea();
        JScrollPane scroll = new JScrollPane(studentCourseArea);

        studentPanel.add(left, BorderLayout.WEST);
        studentPanel.add(scroll, BorderLayout.CENTER);

        view.addActionListener(e -> displayStudentCourses());
        logout.addActionListener(e -> switchPanel(loginPanel));
    }

    private void displayStudentCourses() {
        studentCourseArea.setText("");
        for (Course c : courses) {
            studentCourseArea.append("• " + c.getTitle() + "\n");
            for (Lesson l : c.getLessons()) {
                studentCourseArea.append("    - " + l.getTitle() + ": " + l.getContent() + "\n");
            }
            studentCourseArea.append("\n");
        }
    }


/*
Here's the student panel dashboard. On the left, there’s a side panel with buttons for "View Courses" and "Logout". 
The big area in the middle now shows not just the courses, but also the lessons inside each course along with their content. 
Clicking "View Courses" displays all the courses and their lessons with details, while "Logout" takes the user back to the login screen.
*/


    private void initInstructorPanel() {
        instructorPanel = createDashboard("Instructor Dashboard");

        JPanel left = createSidePanel();
        JButton view = styledButton("View Courses", BTN_MAIN);
        JButton addCourseBtn = styledButton("Add Course", BTN_MAIN);
        JButton addLessonBtn = styledButton("Add Lesson", BTN_MAIN);
        JButton logout = styledButton("Logout", BTN_LOGOUT);

        left.add(view);
        left.add(addCourseBtn);
        left.add(addLessonBtn);
        left.add(logout);

        instructorCourseArea = createTextArea();
        JScrollPane scroll = new JScrollPane(instructorCourseArea);

        instructorPanel.add(left, BorderLayout.WEST);
        instructorPanel.add(scroll, BorderLayout.CENTER);

        // View courses and lessons
        view.addActionListener(e -> displayInstructorCourses());

        // Add a new course
        addCourseBtn.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Course Title:");
            if (title != null && !title.isEmpty()) {
                courses.add(new Course(title));
                displayInstructorCourses();
            }
        });

        // Add a lesson to a course
        addLessonBtn.addActionListener(e -> {
            if (courses.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No courses available. Add a course first.");
                return;
            }

            // Choose which course to add lesson
            String[] courseTitles = courses.stream().map(Course::getTitle).toArray(String[]::new);
            String selectedCourse = (String) JOptionPane.showInputDialog(
                    frame, "Select Course:", "Add Lesson", JOptionPane.QUESTION_MESSAGE, 
                    null, courseTitles, courseTitles[0]);

            if (selectedCourse != null) {
                String lessonTitle = JOptionPane.showInputDialog("Lesson Title:");
                String lessonContent = JOptionPane.showInputDialog("Lesson Content:");
                if (lessonTitle != null && !lessonTitle.isEmpty() && lessonContent != null) {
                    for (Course c : courses) {
                        if (c.getTitle().equals(selectedCourse)) {
                            c.addLesson(new Lesson(lessonTitle, lessonContent));
                            break;
                        }
                    }
                    displayInstructorCourses();
                }
            }
        });

        // Logout
        logout.addActionListener(e -> switchPanel(loginPanel));
    }

    private void displayInstructorCourses() {
        instructorCourseArea.setText("");
        for (Course c : courses) {
            instructorCourseArea.append("• " + c.getTitle() + "\n");
            for (Lesson l : c.getLessons()) {
                instructorCourseArea.append("    - " + l.getTitle() + ": " + l.getContent() + "\n");
            }
            instructorCourseArea.append("\n");
        }
    }
    
/*
And for the instructor panel dashboard screen has also a side panel with buttons to view courses, add a course, add a lesson, and log out. 
Instructors now can create new courses or add lessons with both title and content to existing courses so all courses and their 
lessons are displayed in the main area, so the instructor can see the full course structure. When a student logs in, 
they can view all the courses and the lessons with their content that were created by the instructor. 
This makes the student panel similar, but students can only view courses and lessons without editing them.
*/

    
/*
Welp the rest helper methods used to make the LMS interface that work functionly and properly. 
createDashboard() makes the top title for a panel. 
createSidePanel() makes a side panel for buttons. 
styledButton() makes buttons with colors and font. 
createField() and createPasswordField() make input boxes for username and password. 
createTextArea() makes a box to show courses. 
switchPanel() changes the screen from login to dashboard or between student and instructor. 
main() starts the program and opens the LMS window. That's all :)
*/

    

    private JPanel createDashboard(String titleText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_MAIN);

        JLabel title = new JLabel(titleText, SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        panel.add(title, BorderLayout.NORTH);
        return panel;
    }

    private JPanel createSidePanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 12, 12));
        panel.setPreferredSize(new Dimension(200, 0));
        panel.setBackground(BG_SIDE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        return panel;
    }

    private JButton styledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(TXT_LIGHT);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        return btn;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        return field;
    }

    private JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        return area;
    }

    private void switchPanel(JPanel panel) {
        frame.getContentPane().removeAll();
        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    public static void main(String[] args) {
        new LMS();
    }
}

