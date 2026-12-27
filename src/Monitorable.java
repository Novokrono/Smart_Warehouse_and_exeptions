public interface Monitorable {

    int getSignalStrength();

    default void status() {
        System.out.println("Signal strength: " + getSignalStrength() + "%");
    }
}