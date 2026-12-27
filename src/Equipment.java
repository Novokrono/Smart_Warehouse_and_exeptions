public abstract class Equipment {

    private int id;
    private String name;

    public Equipment(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract void work();

    public void status() {
        System.out.println("Equipment: " + id + " - " + name);
    }
}
