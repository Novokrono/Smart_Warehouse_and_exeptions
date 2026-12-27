public class Game {
    private int id;
    private String name;
    private int totalCopies;
    private int availableCopies;

    public Game(int id, String name, int totalCopies) {
        this.id = id;
        this.name = name;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public int getId() {
        return id;
    }

    public void borrow(int amount) throws GameStockException {
        checkAmount(amount);
        if (amount > availableCopies) {
            throw new GameStockException("Not enough available copies.");
        }
        availableCopies -= amount;
    }

    public void returnCopies(int amount) throws GameStockException {
        checkAmount(amount);
        if (amount > totalCopies - availableCopies) {
            throw new GameStockException("Cannot return more copies than were borrowed.");
        }
        availableCopies += amount;
    }

    private void checkAmount(int amount) {
        if (amount < 1) {
            throw new InvalidAmountException("Amount must be positive.");
        }
    }

    @Override
    public String toString() {
        return id + " | " + name + " | Available: " + availableCopies + "/" + totalCopies;
    }
}