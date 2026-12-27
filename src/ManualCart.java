public class ManualCart extends Equipment {
    public ManualCart(int id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("Moving boxes manually");
    }
}
