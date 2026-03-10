package edu.kit.informatik.model.construct;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Crop;

/**
 * This interface models a tile, that can be placed on the GameBoard.
 * A Tile can either be a Field to grow crops on or a Barn to store crops in.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */

public interface Tile {
    /**
     * Is used when a tile has no countdown.
     */
    int NO_COUNTDOWN = 0;

    /**
     * Method is used to plant a crop on an empty Field.
     *
     * @param crop Crop that will be planted on the field
     * @throws GameException this method can not be used on the barn or on a non-empty field
     */
    void plant(Crop crop) throws GameException;

    /**
     * Method is used to harvest from a field and store the harvested crops in the Barn.
     *
     * @param amount the amount that should be harvested from the field
     * @throws GameException can not be used on the barn
     */
    void harvest(int amount) throws GameException;

    /**
     * Method is used to test whether a Tile currently has a countdown.
     *
     * @return {@code true} if Tile currently has a countdown, {@code false} otherwise
     */
    boolean hasCountdown();

    /**
     * Method is used on a tile whenever a new round starts.
     * Grows the crops on a field.
     * Spoils the Vegetables in the barn.
     *
     * @return indicates how many crops have grown on the field or how many crops spoiled in the barn
     */
    int nextRound();

    /**
     * Method that tests whether the field is empty or the barn currently stores no crops.
     *
     * @return boolean {@code true} if the field or barn has no crops, {@code false} otherwise
     */
    boolean isEmpty();

    /**
     * Getter for the current Crop
     *
     * @return the crop that is currently planted on a field.
     * @throws GameException can not be used on the barn
     */
    Crop getCurrentCrop() throws GameException;

    /**
     * Getter for the current CropCount
     *
     * @return the amount of crops currently planted on the field or stored in the barn.
     */
    int getCropCount();

    /**
     * Getter for the current RoundCount
     *
     * @return indicating the countdown on a field or the spoilage count of the barn
     */
    int getRoundCount();

    /**
     * Getter for the current FieldType of this Tile.
     *
     * @return FieldType returns the specific type of this field or barn
     */
    FieldType getType();
}
