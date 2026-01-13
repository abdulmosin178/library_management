public class Student extends User {

    public Student(int userId, String name) {
        super(userId, name);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}