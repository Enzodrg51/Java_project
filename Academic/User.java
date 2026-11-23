package Academic;

public class User{
    private String name;
    private int ID;

    public User(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public String toString() {
        return ID + " - " + name;
    }
}