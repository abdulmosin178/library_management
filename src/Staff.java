public class Staff extends User {

    public Staff(int userId, String name) {
        super(userId, name);
    }

    @Override
    public String getUserType() {
        return "Staff";
    }
}
