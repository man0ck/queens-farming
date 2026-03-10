package edu.kit.informatik.model;

import java.util.EnumMap;
import java.util.Map;

/**
 * This class models a market, that changes the current price of a crop according to the sold amount.
 * The concrete prices of a crop are defined in the crop enum.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Market {

    private static final int INITIAL_MUSHROOM_CARROT_POINTER = 2;
    private static final int INITIAL_TOMATO_SALAD_POINTER = 2;

    private int mushroomCarrotPointer;
    private int tomatoSaladPointer;

    private final Map<Crop, Integer> soldCrops;

    /**
     * Constructor for the Market.
     * Sets the initial crop price pointers.
     */
    public Market() {
        this.mushroomCarrotPointer = INITIAL_MUSHROOM_CARROT_POINTER;
        this.tomatoSaladPointer = INITIAL_TOMATO_SALAD_POINTER;
        this.soldCrops = new EnumMap<>(Crop.class);
        this.soldCrops.put(Crop.MUSHROOM, 0);
        this.soldCrops.put(Crop.CARROT, 0);
        this.soldCrops.put(Crop.TOMATO, 0);
        this.soldCrops.put(Crop.SALAD, 0);
    }

    /**
     * Method is used to execute the sell command.
     *
     * @param crop Crop to be sold
     * @return the price for which this crop has been sold
     */
    public int sell(Crop crop) {
        this.soldCrops.put(crop, this.soldCrops.get(crop) + 1);
        return getPrice(crop);
    }

    /**
     * Method is used to sell multiple crops of one kind.
     *
     * @param crop   crop to be sold
     * @param amount amount of crops to be sold
     * @return the amount of gold that was earned by selling this amount of crops
     */
    public int sellByAmount(Crop crop, int amount) {
        this.soldCrops.put(crop, this.soldCrops.get(crop) + amount);
        return amount * getPrice(crop);
    }

    /**
     * Updates the prices for all crops, by calculating new price pointers.
     * The new price depends on the amounts that were sold in the last turn.
     * Prices are only updated if it is a new players turn.
     */
    public void calculatePrices() {
        int pointerMovement = (soldCrops.get(Crop.CARROT) - soldCrops.get(Crop.MUSHROOM)) / 2;

        this.mushroomCarrotPointer = Math.clamp(
                (long)mushroomCarrotPointer + pointerMovement,
                0,
                Crop.MUSHROOM.getPrices().length - 1
        );

        pointerMovement = (soldCrops.get(Crop.SALAD) - soldCrops.get(Crop.TOMATO)) / 2;

        this.tomatoSaladPointer = Math.clamp(
                (long)tomatoSaladPointer + pointerMovement,
                0,
                Crop.TOMATO.getPrices().length - 1
        );

        // Resets the sold crops count after each player's turn
        this.soldCrops.replaceAll((_, _) -> 0);
    }

    /**
     * Getter for the current price of a crop.
     *
     * @param crop demanded crop
     * @return representing the current price of this crop in gold, {@code -1} if unknown
     */
    public int getPrice(Crop crop) {
        if (crop.equals(Crop.MUSHROOM) || crop.equals(Crop.CARROT)) {
            return crop.getPrices()[this.mushroomCarrotPointer];
        } else if (crop.equals(Crop.TOMATO) || crop.equals(Crop.SALAD)) {
            return crop.getPrices()[this.tomatoSaladPointer];
        }
        return -1;
    }
}
