public class WiredScanner extends Equipment implements Connectable {
    public WiredScanner(int id, String name) {
        super(id, name);
    }

    @Override
    public void work() {
        System.out.println("Scanning inventory");
    }

    @Override
    public void connect(String network) throws InvalidNetworkException {
        Connectable.checkNetwork(network);
        System.out.println("Wired: " + network);
    }
}