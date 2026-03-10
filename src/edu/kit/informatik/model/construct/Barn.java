package edu.kit.informatik.model.construct;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Crop;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the barn of player.
 * It is used to store the crops of the player.
 * The crops that are stored in the barn can spoil, in this case all crops are removed.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Barn implements Tile {

    private static final int INITIAL_SPOILAGE_TIME = 6;
    private static final int INITIAL_CARROT_COUNT = 1;
    private static final int INITIAL_MUSHROOM_COUNT = 1;
    private static final int INITIAL_SALAD_COUNT = 1;
    private static final int INITIAL_TOMATO_COUNT = 1;
    private static final int EMPTY_STORAGE = 0;
    private static final int NOTHING_SPOILED = 0;
    private static final String CAN_NOT_REMOVE = "can not remove %s from storage!";
    private static final String CAN_NOT_PLANT = "can not plant on barn!";
    private static final String CAN_NOT_HARVEST = "can not harvest from barn!";
    private static final String NO_CURRENT_CROP = "barn has no current crop!";

    private final Map<Crop, Integer> storage;
    private final FieldType type;
    private int roundCount;

    /**
     * Constructor of the barn.
     * Fills the barn with the initial amount of crops.
     */
    public Barn() {
        this.type = FieldType.BARN;
        this.storage = new EnumMap<>(Crop.class);
        this.roundCount = INITIAL_SPOILAGE_TIME;
        this.storage.put(Crop.CARROT, INITIAL_CARROT_COUNT);
        this.storage.put(Crop.MUSHROOM, INITIAL_MUSHROOM_COUNT);
        this.storage.put(Crop.SALAD, INITIAL_SALAD_COUNT);
        this.storage.put(Crop.TOMATO, INITIAL_TOMATO_COUNT);
    }

    /**
     * Stores a certain amount of crops in the barn.
     *
     * @param crop   the type of crop to be stored
     * @param amount the amount to be stored
     */
    public void store(Crop crop, int amount) {
        if (amount > 0 && isEmpty()) {
            this.roundCount = INITIAL_SPOILAGE_TIME;
        }
        this.storage.put(crop, this.storage.get(crop) + amount);
    }


    /**
     * Getter for the amount of currently stored crops of one kind.
     *
     * @param crop Crop that is looked up
     * @return amount of the specific crop
     */
    public int getAmount(Crop crop) {
        return this.storage.get(crop);
    }

    /**
     * Getter for the amount of all stored crops.
     *
     * @return the sum of all stored crops
     */
    @Override
    public int getCropCount() {
        int sum = 0;
        for (Crop crop : Crop.values()) {
            sum += this.storage.get(crop);
        }
        return sum;
    }

    /**
     * Getter for a list of the currently stored crops,these are crops with a stored amount > 0
     *
     * @return List of Crops that are currently stored in the barn
     */
    public List<Crop> getStoredCrops() {
        List<Crop> storedCrops = new ArrayList<>();
        for (Crop crop : Crop.values()) {
            if (this.storage.get(crop) > EMPTY_STORAGE) {
                storedCrops.add(crop);
            }
        }
        return storedCrops;
    }

    /**
     * Removes one crop from the barn if possible
     *
     * @param crop Crop to be removed
     * @throws GameException if the barn does not contain a single crop of this kind
     */
    public void remove(Crop crop) throws GameException {
        if (this.storage.get(crop) == EMPTY_STORAGE) {
            throw new GameException(String.format(CAN_NOT_REMOVE, crop.name()));
        }
        this.storage.put(crop, this.storage.get(crop) - 1);
        if (isEmpty()) {
            this.roundCount = NO_COUNTDOWN;
        }
    }

    /**
     * Removes all stored crops of this kind.
     *
     * @param crop Kind of crop to be removed
     */
    public void removeAll(Crop crop) {
        this.storage.put(crop, EMPTY_STORAGE);
        if (isEmpty()) {
            this.roundCount = NO_COUNTDOWN;
        }
    }

    @Override
    public int nextRound() {
        if (isEmpty()) {
            return NOTHING_SPOILED;
        }
        this.roundCount--;
        if (this.roundCount == Tile.NO_COUNTDOWN) {
            int spoiledCrops = getCropCount();
            this.storage.replaceAll((_, _) -> EMPTY_STORAGE); //removes all stored crops
            return spoiledCrops;
        }
        return NOTHING_SPOILED;
    }

    @Override
    public boolean isEmpty() {
        for (Integer amount : this.storage.values()) {
            if (amount != EMPTY_STORAGE) {
                return false;
            }
        }
        return true;
    }

    /**
     * Tests if the barn contains at least one crop of this kind.
     *
     * @param crop Crop to be tested
     * @return {@code true} if barn contains this crop, {@code false} otherwise
     */
    public boolean contains(Crop crop) {
        return getAmount(crop) > EMPTY_STORAGE;
    }

    @Override
    public int getRoundCount() throws GameException {
        return roundCount;
    }

    @Override
    public boolean hasCountdown() throws GameException {
        return this.roundCount != NO_COUNTDOWN;
    }

    @Override
    public FieldType getType() throws GameException {
        return type;
    }

    @Override
    public void plant(Crop crop) throws GameException {
        throw new GameException(CAN_NOT_PLANT);
    }

    @Override
    public void harvest(int amount) throws GameException {
        throw new GameException(CAN_NOT_HARVEST);
    }

    @Override
    public Crop getCurrentCrop() throws GameException {
        throw new GameException(NO_CURRENT_CROP);
    }
}
