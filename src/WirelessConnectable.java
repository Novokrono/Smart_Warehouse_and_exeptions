public interface WirelessConnectable extends Connectable {

    void connectWireless(String network) throws InvalidNetworkException;

    @Override
    default void connect(String network) throws InvalidNetworkException {
        connectWireless(network);
    }

    @Override
    default void connect(String network) {
        connectWireless(network);
    }

    @Override
    default void status() {
        Connectable.super.status();
        System.out.println("Wireless connection");
    }
}