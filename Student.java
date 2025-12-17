package PROJECT;
public class Student extends User {

    public Student(String username, String password) {
        super(username, password, "STUDENT");
    }

    @Override
    public void showDashboard() {
        System.out.println("Student Dashboard");
    }
}

/*
This another class represent as Student in this system, and it extends to the User class so again it inherits username, password, and role.
The role is automatically set to "STUDENT" when a Student object is created and showDashboard() method is overridden 
to display the student dashboard.
*/