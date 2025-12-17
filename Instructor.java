package PROJECT;
public class Instructor extends User {

    public Instructor(String username, String password) {
        super(username, password, "INSTRUCTOR");
    }

    @Override
    public void showDashboard() {
        System.out.println("Instructor Dashboard");
    }
}

/*
Now this class represents as Instructor in this system it extends the User class, then inherits 
the username, password, and role once again. The role is set to "INSTRUCTOR" once the object is created then
the showDashboard() method is overridden to show the instructor dashboard.
*/