package edu.kit.informatik.model;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.construct.Barn;
import edu.kit.informatik.model.construct.Tile;
import edu.kit.informatik.util.Coordinate;

import java.util.Optional;

/**
 * This interface models the functions of a GameBoard for QueensFarming.
 * It provides functionalities for the players to interact with their GameBoard.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public interface Board {

    /**
     * Adds a given tile to the board.
     *
     * @param coordinate the coordinate of the tile on the board
     * @param tile       the tile that should be added
     */
    void addTile(Coordinate coordinate, Tile tile);

    /**
     * Finds a tile on the board.
     *
     * @param column the x-coordinate
     * @param row    the y-coordinate
     * @return an optional containing the tile, or an empty optional if no tile exists for the given coordinates
     */
    Optional<Tile> getTile(int column, int row);

    /**
     * Executes the plant command.
     *
     * @param coordinate the coordinate that determines where a crop will be planted
     * @param crop       the crop to be planted on the field
     * @throws GameException if the player cannot plant on the tile or the barn does not contain the needed crop
     */
    void plant(Coordinate coordinate, Crop crop) throws GameException;

    /**
     * Executes the harvest command.
     *
     * @param coordinate the coordinate that determines from which field should be harvested
     * @param amount     determines the amount that should be harvested
     * @return the crop that has been harvested
     * @throws GameException if harvest is called on the barn
     */
    Crop harvest(Coordinate coordinate, int amount) throws GameException;

    /**
     * Provides access to the barn.
     *
     * @return the barn of this game board
     */
    Barn getBarn();

    /**
     * Tests if the player can purchase this field.
     *
     * @param coordinate the coordinate of the tile to be tested
     * @return {@code true} if the player can purchase the tile, {@code false} otherwise
     */
    boolean fieldAvailable(Coordinate coordinate);

    /**
     * Grows all fields on this board.
     *
     * @return the amount of crops that have grown on this field
     */
    int growFields();

    /**
     * Decreases the spoilage countdown of this board's barn.
     *
     * @return {@code true} if crops have spoiled, {@code false} otherwise
     */
    boolean spoilBarn();

    /**
     * Determines the price of a tile on this board.
     *
     * @param coordinate the coordinate of the tile in question
     * @return the amount of gold that this tile costs
     */
    int getTilePrice(Coordinate coordinate);

    /**
     * Gets the upper boundary of this board.
     *
     * @return the greatest y-coordinate of a tile on this board
     */
    int getGreatestYCoordinate();

    /**
     * Gets the lower boundary of this board.
     *
     * @return the smallest y-coordinate of a tile on this board
     */
    int getSmallestYCoordinate();

    /**
     * Gets the right side boundary of this board.
     *
     * @return the greatest x-coordinate of a tile on this board
     */
    int getGreatestXCoordinate();

    /**
     * Gets the left side boundary of this board.
     *
     * @return the smallest x-coordinate of a tile on this board
     */
    int getSmallestXCoordinate();
}
