package edu.kit.informatik.model;

/**
 * This enum defines the different types of crops in this game.
 * It is used to specify how long a crop takes to grow, and to store their names and prices.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public enum Crop {
    /**
     * Mushrooms can only grow in a Forest or Garden. Prices are connected to the carrot prices.
     */
    MUSHROOM("mushroom", "M", "mushrooms", 4, 12, 15, 16, 17, 20),
    /**
     * Carrots can grow in a Forest or Garden. Prices are connected to mushroom prices.
     */
    CARROT("carrot", "C", "carrots", 1, 3, 2, 2, 2, 1),
    /**
     * Tomatoes can grow in a Garden or Field. Tomato prices are connected to salad prices.
     */
    TOMATO("tomato", "T", "tomatoes", 3, 3, 5, 6, 7, 9),
    /**
     * Salads can grow in a Garden or Field. Salad prices are connected to tomato prices.
     */
    SALAD("salad", "S", "salads", 2, 6, 5, 4, 3, 2);

    private static final String REGEX_DELIMINATOR = "|";
    private static final String REGEX_START_BARRIER = "(";
    private static final String REGEX_END_BARRIER = ")";

    private final String name;
    private final String shortName;
    private final String plural;
    private final int growthPeriod;
    private final int[] prices;

    /**
     * Constructor for the CropType.
     *
     * @param name         name of the crop
     * @param shortName    short name of the crop. Is used to display that Crop is planted on a Field
     * @param plural       plural form of the crop names
     * @param growthPeriod time it takes to grow
     * @param prices       Array containing the prices of this crop
     */
    Crop(String name, String shortName, String plural, int growthPeriod, int... prices) {
        this.name = name;
        this.shortName = shortName;
        this.plural = plural;
        this.growthPeriod = growthPeriod;
        this.prices = prices;
    }

    /**
     * Getter for the time it takes to grow for this crop.
     *
     * @return how many rounds it takes to double its crop count
     */
    public int getGrowthPeriod() {
        return this.growthPeriod;
    }

    /**
     * Can be used to get a Crop object by its name.
     *
     * @param name name of the demanded crop
     * @return crop instance if one matches the provided name, {@code null} otherwise
     */
    public static Crop getByName(String name) {
        for (Crop crop : values()) {
            if (crop.name.equals(name)) {
                return crop;
            }
        }
        return null;
    }

    /**
     * Getter for the name of this crop
     *
     * @return name of the crop
     */
    public String getName() {
        return this.name;
    }

    /**
     * Getter for the short name of this crop
     *
     * @return short name of the crop
     */
    public String getShortName() {
        return this.shortName;
    }

    /**
     * Getter for the plural form of this crops name
     *
     * @return the plural form of this crops name
     */
    public String getPlural() {
        return this.plural;
    }

    /**
     * Getter for the prices of this crop
     *
     * @return Array containing all the possible prices for this crop
     */
    public int[] getPrices() {
        return prices.clone();
    }

    /**
     * Provides a Regex that can be used to test if a String equals a valid crop name
     *
     * @return String used as a regex
     */
    public static String getValidCropRegex() {
        StringBuilder regexBuilder = new StringBuilder(REGEX_START_BARRIER);
        for (Crop crop : values()) {
            regexBuilder.append(crop.getName()).append(REGEX_DELIMINATOR);
        }
        regexBuilder.deleteCharAt(regexBuilder.length() - 1);
        regexBuilder.append(REGEX_END_BARRIER);
        return regexBuilder.toString();
    }
}
