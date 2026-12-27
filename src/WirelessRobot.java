public class WirelessRobot extends Equipment implements WirelessConnectable, Monitorable {
    private int signalStrength;

    public WirelessRobot(int id, String name, int signalStrength) {
        super(id, name);
        this.signalStrength = signalStrength;
    }

    @Override
    public void work() {
        System.out.println("Moving boxes automatically");
    }

    @Override
    public void connectWireless(String network) throws InvalidNetworkException {
        Connectable.checkNetwork(network);
        System.out.println("Wireless robot: connected to " + network);
    }

    @Override
    public int getSignalStrength() {
        return signalStrength;
    }
}