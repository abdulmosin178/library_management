public abstract class User {

    private int userId;
    private String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public abstract String getUserType();

    public void displayAll() {
        System.out.println("User ID   : " + userId);
        System.out.println("Name      : " + name);
        System.out.println("Type      : " + getUserType());
        System.out.println("------------------------");
    }
}
