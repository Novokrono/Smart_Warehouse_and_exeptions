public class GameLibrary {
    private Game[] games;

    public GameLibrary() {
        games = new Game[]{
                new Game(101, "Minecraft", 3),
                new Game(102, "Rocket League", 2),
                new Game(103, "Stardew Valley", 1),
                new Game(104, "Terraria", 4)
        };
    }

    public Game findGame(int id) {
        for (Game game : games) {
            if (game.getId() == id) {
                return game;
            }
        }
        throw new GameNotFoundException("Game " + id + " was not found.");
    }

    public void borrowGame(int id, int amount) throws GameStockException {
        findGame(id).borrow(amount);
    }

    public void returnGame(int id, int amount) throws GameStockException {
        findGame(id).returnCopies(amount);
    }

    public void printGames() {
        for (Game game : games) {
            System.out.println(game);
        }
    }
}