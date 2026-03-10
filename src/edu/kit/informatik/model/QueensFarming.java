package edu.kit.informatik.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the game QueensFarming.
 * It manages the different players and the game flow.
 * * @author Manuel Ockenfuss
 *
 * @version 1.0
 */
public class QueensFarming {
    private final Market market;
    private final Player[] players;
    private Player currentPlayer;

    private final int maxGold;
    private int playerPointer;
    private int playerActionCount;
    private boolean gameRunning;

    /**
     * Constructs a new game.
     * Creates a stack of available fields, a market that can be accessed by each player,
     * and an array of all participating players.
     * * @param seed        the seed used to shuffle the stack of available fields
     *
     * @param initialGold the amount of gold with which each player starts the game
     * @param maxGold     the minimal amount of gold that must be reached by a player to win the game
     * @param names       a list containing all the player names; two players might have the same name
     */
    public QueensFarming(long seed, int initialGold, int maxGold, List<String> names) {
        Stack stack = new Stack(seed, names.size());
        this.market = new Market();
        this.gameRunning = true;
        this.maxGold = maxGold;
        this.playerActionCount = 0;
        this.playerPointer = 0;

        this.players = new Player[names.size()];

        for (int playerId = 0; playerId < names.size(); playerId++) {
            players[playerId] = new Player(names.get(playerId), initialGold, stack, market);
        }
        this.currentPlayer = players[0];
    }

    /**
     * Evaluates the current state of the game.
     * It updates the game after each action and indicates whether a game message is expected before the next turn.
     * * @return {@code true} if a game message is expected before the next turn, {@code false} otherwise
     */
    public boolean evaluate() {
        if (this.playerActionCount < 2 && gameRunning) {
            return false;
        }
        //In this case it is the next players turn
        this.market.calculatePrices();
        this.playerActionCount = 0;
        this.playerPointer++;
        if (this.playerPointer == players.length) {
            this.playerPointer = 0;
            nextRound();
        }
        this.currentPlayer = players[playerPointer];
        return true;
    }

    /**
     * Updates the game board of each player and tests whether a player has won the game.
     */
    private void nextRound() {
        for (Player player : players) {
            player.nextRound();
            if (player.getGold() >= maxGold) {
                this.gameRunning = false;
            }
        }
    }

    /**
     * Gets a list of the names of all players that have won the game in its current state.
     * If no player has enough gold to win by reaching the required amount of gold, the list will contain the names of
     * all players that share the most amount of gold currently owned by one or more players.
     * * @return a list containing the names of the current winners
     */
    public List<String> getWinnerList() {
        List<String> winnerNames = new ArrayList<>();
        int maxOwnedGold = 0;

        for (Player player : players) {
            if (player.getGold() > maxGold) {
                winnerNames.add(player.getName());
            } else {
                maxOwnedGold = Math.max(maxOwnedGold, player.getGold());
            }
        }

        if (!winnerNames.isEmpty()) {
            return winnerNames;
        }

        for (Player player : players) {
            if (player.getGold() == maxOwnedGold) {
                winnerNames.add(player.getName());
            }
        }
        return winnerNames;
    }

    /**
     * Gets the currently active player of the game.
     * All commands entered by the user will be executed for this player.
     * * @return the currently active player
     */
    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    /**
     * Gets a player by using their unique ID.
     * The player ID represents the order in which the player names were entered during initialization.
     * * @param id an ID ranging from 0 to (amount of players) - 1
     *
     * @return the player with the specified ID
     */
    public Player getPlayerById(int id) {
        return players[id];
    }

    /**
     * Gets the player count of this game.
     * * @return the amount of active players in this game
     */
    public int getPlayerCount() {
        return this.players.length;
    }

    /**
     * Gets the market of this game.
     * This is used to access the current crop prices.
     * * @return the market of this game
     */
    public Market getMarket() {
        return this.market;
    }

    /**
     * Stops this game.
     * After the execution of this method, no more user input will be taken and the game cannot be reactivated.
     */
    public void stopGame() {
        this.gameRunning = false;
    }

    /**
     * Tests if this game is still active.
     * * @return {@code true} if the game is still running, {@code false} otherwise
     */
    public boolean isGameRunning() {
        return gameRunning;
    }

    /**
     * Registers that a player successfully used a command that consumes one of their two possible actions.
     */
    public void playerUsedAction() {
        this.playerActionCount++;
    }
}
