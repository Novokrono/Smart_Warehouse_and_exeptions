public class WarehouseProgram {

    public static void main(String[] args) {
        new WarehouseProgram().start();
    }

    public void start() {
        ManualCart cart = new ManualCart(101, "Manual cart");
        WiredScanner scanner = new WiredScanner(102, "Wired scanner");
        WirelessRobot robot = new WirelessRobot(103, "Wireless robot", 75);
        ControlStation station = new ControlStation(90);

        // 1
        Equipment[] equipment = {cart, scanner, robot};
        for (Equipment e : equipment) {
            e.status();
            e.work();
        }

        // 2
        Connectable[] connectables = {scanner, robot, station};
        connectAll(connectables, "WarehouseNet");
        connectAll(connectables, "");

        // 3
        for (Connectable c : connectables) {
            if (c instanceof Monitorable) {
                Monitorable m = (Monitorable) c;
                System.out.println(m.getSignalStrength());
            }
        }

        // 4
        Monitorable[] monitorables = {robot, station};
        System.out.println(averageSignal(monitorables));   // 82.5
    }

    public void connectAll(Connectable[] items, String network) {
        for (Connectable c : items) {
            try {
                c.connect(network);
                c.status();
            } catch (InvalidNetworkException ex) {
                System.out.println(ex.getMessage());
            } finally {
                System.out.println("Connection attempt finished");
            }
        }
    }

    public double averageSignal(Monitorable[] items) {
        int sum = 0;
        for (Monitorable m : items) {
            sum += m.getSignalStrength();
        }
        return (double) sum / items.length;
    }
}