public class Developer {
    private String name;
    private Integer ID;

    public Developer(String name, Integer ID) {
        this.name = name;
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public Integer getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Developer id=" + ID + " name=" + name ;
    }
}
