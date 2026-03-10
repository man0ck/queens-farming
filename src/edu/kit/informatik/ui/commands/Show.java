package edu.kit.informatik.ui.commands;

import edu.kit.informatik.model.Board;
import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.model.Crop;
import edu.kit.informatik.model.construct.Barn;
import edu.kit.informatik.model.construct.FieldType;
import edu.kit.informatik.model.construct.Tile;
import edu.kit.informatik.ui.Session;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;

/**
 * Class that represents an executable that is used to execute the show command.
 * Players can display their barn, their board or the current market.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Show implements Command {
    private static final String COMMAND_NAME = "show";
    private static final String BARN_PARAMETER = "barn";
    private static final String MARKET_PARAMETER = "market";
    private static final String BOARD_PARAMETER = "board";

    private static final String TRANSPARENT = " ";

    private static final String GOLD_LINE_MARKER = "Gold";
    private static final String SUM_LINE_MARKER = "Sum";
    private static final String BARN_TITLE = "Barn";
    private static final String SPOILS_PLURAL = " (spoils in %d turns)";
    private static final String SPOILS_SINGULAR = " (spoils in %d turn)";
    private static final String BARN_BOTTOM_DELIMITER = "-";
    private static final String KEY_VALUE_SEPARATOR = ": ";

    private static final String FIELD_CROP_LINE = "  %s  ";
    private static final String FIELD_CAPACITY_LINE = " %d/%d ";
    private static final String FIELD_DELIMITER = "|";
    private static final String NO_COUNTDOWN = "*";
    private static final int INNER_FIELD_WIDTH = 5;

    /**
     * Getter for this command name. Is used to match the user input to the show command.
     *
     * @return String name of this command.
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the given arguments match the required format. And executes the according show command if they do.
     *
     * @param game             The game instance of QueensFarming, that is used to display the current state of the game.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         possible arguments are: "board", "barn" and "market"
     * @return String containing a representation of the demanded game characteristics, as specified in the task.
     * Returns an error message if the arguments do not match the required form.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        return switch (commandArguments) {
            case BARN_PARAMETER -> executeShowBarn(game);
            case MARKET_PARAMETER -> executeShowMarket(game);
            case BOARD_PARAMETER -> executeShowBoard(game);
            default -> Session.ERROR + String.format(INVALID_ARGUMENTS, COMMAND_NAME);
        };
    }

    /**
     * Builds the String representation of the current players game board as specified by the task.
     *
     * @param game instance of QueensFarming to get the current state of the game board.
     * @return String that is used to display the game board.
     */
    private String executeShowBoard(QueensFarming game) {
        Board board = game.getCurrentPlayer().getBoard();
        StringBuilder boardDisplay = new StringBuilder();

        for (int row = board.getGreatestYCoordinate(); row >= board.getSmallestYCoordinate(); row--) {

            StringBuilder firstLine = new StringBuilder(TRANSPARENT);
            StringBuilder secondLine = new StringBuilder(TRANSPARENT);
            StringBuilder thirdLine = new StringBuilder(TRANSPARENT);

            for (int column = board.getSmallestXCoordinate(); column <= board.getGreatestXCoordinate(); column++) {

                Optional<Tile> tile = board.getTile(column, row);
                if (tile.isEmpty()) {
                    firstLine.append(TRANSPARENT.repeat(INNER_FIELD_WIDTH + 1));
                    secondLine.append(TRANSPARENT.repeat(INNER_FIELD_WIDTH + 1));
                    thirdLine.append(TRANSPARENT.repeat(INNER_FIELD_WIDTH + 1));
                } else {
                    String[] tileRepresentation = getTileRepresentation(tile.get());
                    firstLine.deleteCharAt(firstLine.length() - 1);
                    secondLine.deleteCharAt(secondLine.length() - 1);
                    thirdLine.deleteCharAt(thirdLine.length() - 1);
                    firstLine.append(FIELD_DELIMITER).append(tileRepresentation[0]).append(FIELD_DELIMITER);
                    secondLine.append(FIELD_DELIMITER).append(tileRepresentation[1]).append(FIELD_DELIMITER);
                    thirdLine.append(FIELD_DELIMITER).append(tileRepresentation[2]).append(FIELD_DELIMITER);
                }
            }
            boardDisplay.append(firstLine).append(System.lineSeparator());
            boardDisplay.append(secondLine).append(System.lineSeparator());
            boardDisplay.append(thirdLine).append(System.lineSeparator());
        }
        return boardDisplay.substring(0, boardDisplay.length() - System.lineSeparator().length());
    }

    /**
     * This method is used by executeShowBoard to get the String representation of one tile of the game board.
     *
     * @param tile Tile from the game board, that can either be the barn or a field.
     * @return String Array that represents a Tile as demanded in the task.
     * For example:
     * {" Fi 1",
     * "  T  ",
     * " 2/4 ";}
     */
    private String[] getTileRepresentation(Tile tile) {
        if (tile.getType().equals(FieldType.BARN)) {
            return new String[]{
                    TRANSPARENT.repeat(INNER_FIELD_WIDTH),
                    String.format(tile.getType().getBoardDisplay(),
                            tile.hasCountdown() ? tile.getRoundCount() : NO_COUNTDOWN),
                    TRANSPARENT.repeat(INNER_FIELD_WIDTH)
            };
        } else {
            return new String[]{
                    String.format(tile.getType().getBoardDisplay(),
                            tile.hasCountdown() ? tile.getRoundCount() : NO_COUNTDOWN),
                    String.format(FIELD_CROP_LINE, tile.isEmpty() ? TRANSPARENT : tile.getCurrentCrop().getShortName()),
                    String.format(FIELD_CAPACITY_LINE, tile.getCropCount(), tile.getType().getCapacity())
            };
        }
    }

    /**
     * Builds the String representation of the current players barn as specified in the task.
     *
     * @param game instance of QueensFarming to get the current state of the barn.
     * @return String that is used to display the barn.
     */
    private String executeShowBarn(QueensFarming game) {
        Barn barn = game.getCurrentPlayer().getBoard().getBarn();
        StringBuilder barnDisplay = new StringBuilder(BARN_TITLE);

        if (barn.isEmpty()) {
            barnDisplay.append(System.lineSeparator());
            barnDisplay.append(GOLD_LINE_MARKER);
            barnDisplay.append(KEY_VALUE_SEPARATOR);
            barnDisplay.append(game.getCurrentPlayer().getGold());
            return barnDisplay.toString();
        }

        barnDisplay.append(
                String.format(barn.getRoundCount() == 1 ? SPOILS_SINGULAR : SPOILS_PLURAL, barn.getRoundCount()));
        barnDisplay.append(System.lineSeparator());

        List<Crop> sortedStoredCrops = sortVegetable(barn.getStoredCrops(), barn);

        int maxLineLength = 0; //Is used to pad the output with whitespaces so that all crop amounts are right-bound
        int largestDisplayedNumber = Math.max(barn.getCropCount(), game.getCurrentPlayer().getGold());
        for (Crop crop : sortedStoredCrops) {
            maxLineLength = Math.max(maxLineLength, crop.getPlural().length());
        }
        maxLineLength += String.valueOf(largestDisplayedNumber).length();
        maxLineLength += KEY_VALUE_SEPARATOR.length();

        for (Crop crop : sortedStoredCrops) {
            barnDisplay.append(writeBarnLine(crop.getPlural(), barn.getAmount(crop), maxLineLength));
            barnDisplay.append(System.lineSeparator());
        }

        barnDisplay.append(BARN_BOTTOM_DELIMITER.repeat(maxLineLength));
        barnDisplay.append(System.lineSeparator());
        barnDisplay.append(writeBarnLine(SUM_LINE_MARKER, barn.getCropCount(), maxLineLength));
        barnDisplay.append(System.lineSeparator()).append(System.lineSeparator());
        barnDisplay.append(writeBarnLine(GOLD_LINE_MARKER, game.getCurrentPlayer().getGold(), maxLineLength));

        return barnDisplay.toString();
    }

    /**
     * This helper method is used to write each line for the show barn command.
     * It pads the space between the crop name and crop amount with the specified background symbol.
     *
     * @param leftSide  in this case the crop name
     * @param value     in this case the stored amount
     * @param maxLength The length that is demanded by the specified output format
     * @return String that has the demanded length and is padded with the background symbol
     * For example: "carrot:   18" for the demanded output length of 12
     */
    private String writeBarnLine(String leftSide, int value, int maxLength) {
        StringBuilder line = new StringBuilder(leftSide);
        line.append(KEY_VALUE_SEPARATOR);
        int paddingSpace = maxLength - line.length() - String.valueOf(value).length();
        line.append(TRANSPARENT.repeat(paddingSpace));
        line.append(value);
        return line.toString();
    }

    /**
     * This helper method is used to get a lexicographically sorted list of the crops that are stored in the barn.
     *
     * @param crops List of crops to be sorted.
     * @param barn  Barn to get the current amount of stored crops.
     * @return A list of crops first sorted in ascending order by the amount stored in the barn.
     * If multiple crops share the same amount they are then sorted alphabetical by their name.
     */
    private List<Crop> sortVegetable(List<Crop> crops, Barn barn) {
        List<Crop> cropsSortedByAmount = new ArrayList<>();
        Collection<String> cropsSortedByName = new TreeSet<>();
        Comparator<Crop> sortByAmount = Comparator.comparing(barn::getAmount); //sorts crops by their amount in barn

        //TreeSet stores the crop names in alphabetical order.
        for (Crop crop : crops) {
            cropsSortedByName.add(crop.getName());
        }

        for (String name : cropsSortedByName) {
            cropsSortedByAmount.add(Crop.getByName(name));
        }
        cropsSortedByAmount.sort(sortByAmount);
        return cropsSortedByAmount;
    }

    /**
     * Builds the String representation of the current market as specified by the task.
     *
     * @param game instance of QueensFarming to access the current prices.
     * @return String that is used to display the market, containing all crops with their prices.
     */
    private String executeShowMarket(QueensFarming game) {
        int longestVegetablePlural = 0;
        int longestVegetablePrice = 0;

        for (Crop crop : Crop.values()) {
            longestVegetablePlural = Math.max(longestVegetablePlural, crop.getPlural().length());
            int cropPriceLength = String.valueOf(game.getMarket().getPrice(crop)).length();
            longestVegetablePrice = Math.max(longestVegetablePrice, cropPriceLength);
        }

        //Is used to pad each line with the background symbol to match the format requirements for the output.
        int maxLength = longestVegetablePlural + longestVegetablePrice + KEY_VALUE_SEPARATOR.length();

        StringBuilder marketDisplay = new StringBuilder();

        for (Crop crop : Crop.values()) {
            StringBuilder line = new StringBuilder();
            int cropPriceLength = String.valueOf(game.getMarket().getPrice(crop)).length();
            line.append(crop.getPlural()).append(KEY_VALUE_SEPARATOR);
            line.append(TRANSPARENT.repeat(maxLength - cropPriceLength - line.length()));
            line.append(game.getMarket().getPrice(crop));
            marketDisplay.append(line).append(System.lineSeparator());
        }

        return marketDisplay.substring(0, marketDisplay.length() - System.lineSeparator().length());
    }
}
