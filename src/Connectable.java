public interface Connectable {

    void connect(String network) throws InvalidNetworkException;

    static void checkNetwork(String network) throws InvalidNetworkException {
        if (network == null || network.isBlank()) {
            throw new InvalidNetworkException("Invalid network name");
        }
    }
    default void status() {
        System.out.println(getStatusMessage());
    }

    private String getStatusMessage() {
        return "Connection status";
    }
}