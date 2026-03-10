package edu.kit.informatik.model.construct;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Crop;

/**
 * This class represents a Field.
 * It is used to grow crops.
 * Fields my differ in their FieldType, that determines the characteristics of the Field.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Field implements Tile {

    private static final String WRONG_CROP = "can not grow %s on %s!";
    private static final String FIELD_NOT_EMPTY = "can only plant on empty fields!";
    private static final String FIELD_EMPTY = "can not harvest from an empty field!";
    private static final String NOT_ENOUGH_CROPS = "can not harvest more than %d crops from this field!";
    private static final int INITIAL_CROP_COUNT = 1;
    private static final int GROWTH_MULTIPLIER = 2;
    private static final int NOTHING_HAS_GROWN = 0;
    private static final int NO_COUNTDOWN = 0;

    private final FieldType type;
    private Crop currentCrop;
    private int roundCount;
    private int cropCount;

    /**
     * Constructor for the Field.
     *
     * @param type FieldType that determines the characteristics of this field.
     */
    public Field(FieldType type) {
        this.type = type;
    }

    @Override
    public void plant(Crop crop) throws GameException {
        if (!isEmpty()) {
            throw new GameException(FIELD_NOT_EMPTY);
        }
        if (!this.type.canGrow(crop)) {
            throw new GameException(String.format(WRONG_CROP, crop.getName(), type.name()));
        }
        this.currentCrop = crop;
        this.roundCount = crop.getGrowthPeriod();
        this.cropCount = INITIAL_CROP_COUNT;
    }

    @Override
    public void harvest(int amount) throws GameException {
        if (isEmpty()) {
            throw new GameException(FIELD_EMPTY);
        }
        if (amount > this.cropCount) {
            throw new GameException(String.format(NOT_ENOUGH_CROPS, this.cropCount));
        }
        if (isFull()) {
            this.roundCount = this.currentCrop.getGrowthPeriod();
        }
        this.cropCount -= amount;
        if (this.cropCount == 0) {
            this.currentCrop = null;
            this.roundCount = NO_COUNTDOWN;
        }
    }

    @Override
    public int nextRound() {
        if (isEmpty() || isFull()) {
            return NOTHING_HAS_GROWN;
        }
        this.roundCount--;
        if (this.roundCount != NO_COUNTDOWN) {
            return NOTHING_HAS_GROWN;
        }
        int grownCrops = Math.min(this.cropCount * GROWTH_MULTIPLIER, this.type.getCapacity()) - this.cropCount;
        this.cropCount += grownCrops;
        if (!isFull()) {
            this.roundCount = this.currentCrop.getGrowthPeriod();
        }
        return grownCrops;
    }

    @Override
    public boolean isEmpty() {
        return this.currentCrop == null;
    }

    private boolean isFull() {
        return this.cropCount == this.type.getCapacity();
    }

    @Override
    public Crop getCurrentCrop() {
        return this.currentCrop;
    }

    @Override
    public FieldType getType() {
        return this.type;
    }

    @Override
    public int getCropCount() {
        return this.cropCount;
    }

    @Override
    public int getRoundCount() {
        return this.roundCount;
    }

    @Override
    public boolean hasCountdown() {
        return this.roundCount != NO_COUNTDOWN;
    }
}
