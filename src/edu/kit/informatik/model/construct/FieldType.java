package edu.kit.informatik.model.construct;

import edu.kit.informatik.model.Crop;

import java.util.Arrays;
import java.util.List;

/**
 * This enum FieldType is used to set the different characteristics of each field.
 * Fields differ in their capacity, and the kind of crops they can grow.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public enum FieldType {
    /**
     * The FieldType of the Barn. Determines that no crops can be grown on the Barn.
     */
    BARN("Barn", " B %s ", 0, -1),

    /**
     * The Garden can grow every Crop in the game.
     */
    GARDEN("Garden", " G %s ", 2, 2, Crop.CARROT, Crop.SALAD, Crop.MUSHROOM, Crop.TOMATO),

    /**
     * The Field can grow Carrots, Salads, and Tomatoes.
     */
    FIELD("Field", " Fi %s", 3, 4, Crop.CARROT, Crop.SALAD, Crop.TOMATO),

    /**
     * The Large Field can grow the same crops as the field but has twice its capacity.
     */
    LARGE_FIELD("Large Field", "LFi %s", 2, 8, Crop.CARROT, Crop.SALAD, Crop.TOMATO),

    /**
     * The Forest can only grow Mushrooms and Carrots.
     */
    FOREST("Forest", " Fo %s", 2, 4, Crop.CARROT, Crop.MUSHROOM),

    /**
     * The Large Forest can grow the same crops as the Forest but has twice its capacity.
     */
    LARGE_FOREST("Large Forest", "LFo %s", 1, 8, Crop.CARROT, Crop.MUSHROOM);

    private final String name;
    private final String boardDisplay;
    private final int stackOccurrences;
    private final int capacity;
    private final List<Crop> plantables;

    /**
     * Constructor for the FieldType of a Tile.
     *
     * @param name             String; The name of this FieldType.
     * @param boardDisplay     String; The format of how a Tile of this Type should be displayed to the user.
     * @param stackOccurrences integer; The amount initial occurrences in the Stack.
     * @param capacity         integer; The amount of crops that a Field of this type can store.
     * @param plantables       List of Crops that can be grown on this Field.
     */
    FieldType(String name, String boardDisplay, int stackOccurrences, int capacity, Crop... plantables) {
        this.name = name;
        this.boardDisplay = boardDisplay;
        this.stackOccurrences = stackOccurrences;
        this.capacity = capacity;
        this.plantables = Arrays.asList(plantables);
    }

    /**
     * Tests if a field of this type can grow crops of this kind.
     *
     * @param crop Crop to be tested
     * @return {@code true} if crop can be grown on this field, {@code false } otherwise
     */
    public boolean canGrow(Crop crop) {
        return this.plantables.contains(crop);
    }

    /**
     * Getter for the capacity of this field.
     *
     * @return how many crops can be stored on this field
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * Getter for the occurrences of this FieldType in the Stack
     *
     * @return number of occurrences
     */
    public int getStackOccurrences() {
        return this.stackOccurrences;
    }

    /**
     * Getter for the String representation of this FieldType on the board.
     *
     * @return representation that can be used by a formatter
     */
    public String getBoardDisplay() {
        return this.boardDisplay;
    }

    /**
     * Getter for the Name of this FieldType
     *
     * @return name of this FieldType
     */
    public String getName() {
        return this.name;
    }
}
