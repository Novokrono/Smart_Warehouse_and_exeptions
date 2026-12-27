public class ControlStation implements WirelessConnectable, Monitorable {
    private int signalStrength;

    public ControlStation(int signalStrength) {
        this.signalStrength = signalStrength;
    }

    @Override
    public void connectWireless(String network) throws InvalidNetworkException {
        Connectable.checkNetwork(network);
        System.out.println("Control station: connected to " + network);
    }

    @Override
    public int getSignalStrength() {
        return signalStrength;
    }

    @Override
    public void status() {
        WirelessConnectable.super.status();
        Monitorable.super.status();
    }
}