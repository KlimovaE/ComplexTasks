package task1;

import java.util.Objects;

public class User extends Entity{
    private String contact;

    public User(String name, int age, boolean isActive, String contact) {
        super(name, age, isActive);
        this.contact = contact;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public  boolean equals(Object obj) {
        if(super.equals(obj)) return true;
        User user = (User) obj;
        return Objects.equals(contact, user.contact);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (contact != null ? contact.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return super.toString() + "User{" +
                "contact='" + contact + '\'' +
                '}';
    }
}
