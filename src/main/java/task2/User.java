package task2;

public class User {
    private String Name;
    private int age;
    private String email;

    public User(String name, int age, String email) {
        Name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return Name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}
