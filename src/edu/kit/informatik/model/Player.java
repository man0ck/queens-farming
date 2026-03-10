package edu.kit.informatik.model;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.construct.Tile;
import edu.kit.informatik.util.Coordinate;

/**
 * This class models a Player of the game QueensFarming.
 * Each Player has a GameBoard, and access to the current market and stack of available fields in the game.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */

public class Player {

    private static final String NOT_ENOUGH_GOLD = "player does not own enough gold!";

    private static final String FIELD_NOT_AVAILABLE = "this tile is not available!";

    private static final String STACK_IS_EMPTY = "there are no more fields in the stack!";

    private static final String NOT_ENOUGH_CROPS = "can not sell %d %s!";

    private final String name;
    private int gold;

    private int grownVegetables;
    private boolean barnSpoiled;

    private final Board board;
    private final Stack stack;
    private final Market market;


    /**
     * Constructor for a player of this game.
     *
     * @param name   player name
     * @param gold   the initial amount of gold with which a player starts
     * @param stack  a randomly shuffled stack of currently available Fields
     * @param market provides access to the current crop prices
     */
    public Player(String name, int gold, Stack stack, Market market) {
        this.name = name;
        this.gold = gold;
        this.board = new GameBoard();
        this.stack = stack;
        this.market = market;
    }

    /**
     * This method is used to execute the buy land command.
     * If the player has enough gold, the specific tile on his board is available and there are fields left in the stack
     * a new Tile with a random FieldType will be added to his game board.
     *
     * @param coordinate Coordinate of the Tile he wants to purchase
     * @return name of the FieldType that was drawn from the stack
     * @throws GameException will be thrown if the move is illegal for any of the stated reasons
     */
    public String buyLand(Coordinate coordinate) throws GameException {
        if (this.stack.isEmpty()) {
            throw new GameException(STACK_IS_EMPTY);
        }
        if (!this.board.fieldAvailable(coordinate)) {
            throw new GameException(FIELD_NOT_AVAILABLE);
        }
        int price = this.board.getTilePrice(coordinate);
        if (price > this.gold) {
            throw new GameException(NOT_ENOUGH_GOLD);
        }
        Tile field = this.stack.drawField();
        this.board.addTile(coordinate, field);
        this.gold -= price;
        return field.getType().getName();
    }

    /**
     * This method is used to execute the buy vegetable command.
     * If the player owns enough gold, the specified Crop will be added to his barn.
     *
     * @param crop the crop to be bought
     * @return the amount of gold for which this crop has been purchased
     * @throws GameException if the player does not own enough gold to execute this command
     */
    public int buyVegetable(Crop crop) {
        if (this.market.getPrice(crop) > this.gold) {
            throw new GameException(NOT_ENOUGH_GOLD);
        }
        this.board.getBarn().store(crop, 1);
        this.gold -= market.getPrice(crop);
        return market.getPrice(crop);
    }

    /**
     * This method is used to execute the sell all command.
     * All the crops that are currently stored in the barn will be sold for their current price.
     *
     * @return the amount of gold that has been earned
     */
    public int sellAllCrops() {
        int goldEarned = 0;
        for (Crop crop : Crop.values()) {
            goldEarned += this.market.sellByAmount(crop, this.board.getBarn().getAmount(crop));
            this.board.getBarn().removeAll(crop);
        }
        this.gold += goldEarned;
        return goldEarned;
    }

    /**
     * This method is used to execute the sell command.
     *
     * @param crops an array of any length containing crops to be sold. Array can also be empty
     * @return the amount of gold that was earned by selling all these crops
     * @throws GameException if one tries to sell more crops than there are stored in the barn
     */
    public int sellCrops(Crop[] crops) throws GameException {
        for (Crop crop : Crop.values()) {
            int amount = 0;
            for (Crop inputCrop : crops) {
                if (crop.equals(inputCrop)) {
                    amount++;
                }
            }
            if (amount > this.board.getBarn().getAmount(crop)) {
                throw new GameException(String.format(NOT_ENOUGH_CROPS, amount, crop.getPlural()));
            }
        }
        int goldEarned = 0;
        for (Crop crop : crops) {
            goldEarned += this.market.sell(crop);
            this.board.getBarn().remove(crop);
        }
        this.gold += goldEarned;
        return goldEarned;
    }

    /**
     * This method is called whenever a new round begins.
     * It grows all fields of this board and decreases the spoilage countdown of this boards' barn.
     */
    public void nextRound() {
        this.grownVegetables = this.board.growFields();
        this.barnSpoiled = this.board.spoilBarn();
    }

    /**
     * Getter for the amount of vegetables that have grown since the players last turn.
     *
     * @return amount of vegetables
     */
    public int getGrownVegetables() {
        return this.grownVegetables;
    }

    /**
     * Tests if the vegetables in the barn have spoiled.
     *
     * @return {@code true} if the vegetables have spoiled since the last turn, {@code false} otherwise.
     */
    public boolean isBarnSpoiled() {
        return this.barnSpoiled;
    }

    /**
     * Getter for the Game Board of this player.
     *
     * @return board of player
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Getter for the amount of gold that this player currently owns.
     *
     * @return amount of gold
     */
    public int getGold() {
        return this.gold;
    }

    /**
     * Getter for the name of this player
     *
     * @return non-blank string containing the name
     */
    public String getName() {
        return this.name;
    }

}
