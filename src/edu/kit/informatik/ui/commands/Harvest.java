package edu.kit.informatik.ui.commands;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Board;
import edu.kit.informatik.model.Crop;
import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.Session;
import edu.kit.informatik.util.Coordinate;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Class that represents an executable that is used to execute the harvest command.
 * Players can harvest an amount of crops from a field.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Harvest implements Command {
    private static final String COMMAND_NAME = "harvest";
    private static final String HARVEST_ARGUMENTS_REGEX = "^" + Coordinate.COORDINATE_REGEX + " 0*[1-9]+$";
    private static final String HARVESTED_MESSAGE = "You have harvested %d %s.";
    private static final int X_COORDINATE_INDEX = 0;
    private static final int Y_COORDINATE_INDEX = 1;
    private static final int AMOUNT_INDEX = 2;

    /**
     * Getter for this command name. Is used to match the user input to the harvest command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the provided arguments match the required pattern for the harvest command.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         expected Format: "xCoordinate yCoordinate amount".
     * @return String that confirms that a certain amount of a crop has been harvested, otherwise an error message.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (Pattern.compile(HARVEST_ARGUMENTS_REGEX).matcher(commandArguments).matches()) {
            return executeHarvest(game, commandArguments.split(ARGUMENT_SEPARATOR));
        }
        return String.format(INVALID_ARGUMENTS, COMMAND_NAME);
    }

    private String executeHarvest(QueensFarming game, String[] input) {
        Board board = game.getCurrentPlayer().getBoard();
        int amount;
        try {
            amount = Integer.parseInt(input[AMOUNT_INDEX]);
        } catch (NumberFormatException _) {
            return String.format(INTEGER_EXPECTED, input[AMOUNT_INDEX]);
        }
        Optional<Coordinate> optionalCoordinate
                = Command.parseCoordinate(input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        if (optionalCoordinate.isEmpty()) {
            return String.format(INVALID_COORDINATE, input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        }
        Coordinate coordinate = optionalCoordinate.get();
        Crop crop;
        try {
            crop = board.harvest(coordinate, amount);
        } catch (GameException exception) {
            return Session.ERROR + exception.getMessage();
        }
        game.playerUsedAction();
        String cropNameByAmount = amount == 1 ? crop.getName() : crop.getPlural();
        return String.format(HARVESTED_MESSAGE, amount, cropNameByAmount);
    }
}
