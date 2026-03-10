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
 * Class that represents an executable that is used to execute the plant command.
 * Players can plant one crop on an empty field.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Plant implements Command {
    private static final String COMMAND_NAME = "plant";
    private static final String PLANT_REGEX = "^" + Coordinate.COORDINATE_REGEX + " " + Crop.getValidCropRegex() + "$";
    private static final int X_COORDINATE_INDEX = 0;
    private static final int Y_COORDINATE_INDEX = 1;
    private static final int CROP_INDEX = 2;

    /**
     * Getter for this command name. Is used to match the user input to the plant command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the provided arguments match the required pattern for the plant command.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         expected format: "xCoordinate yCoordinate CropName" for example: "-1 0 carrot"
     * @return Empty String if the command was executed successfully, otherwise an error message.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (Pattern.compile(PLANT_REGEX).matcher(commandArguments).matches()) {
            return executePlant(game, commandArguments.split(ARGUMENT_SEPARATOR));
        }
        return String.format(INVALID_ARGUMENTS, COMMAND_NAME);
    }

    private String executePlant(QueensFarming game, String[] input) {
        Crop crop = Crop.getByName(input[CROP_INDEX]);
        Board board = game.getCurrentPlayer().getBoard();

        Optional<Coordinate> optionalCoordinate
                = Command.parseCoordinate(input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        if (optionalCoordinate.isEmpty()) {
            return String.format(INVALID_COORDINATE, input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        }
        Coordinate coordinate = optionalCoordinate.get();

        try {
            board.plant(coordinate, crop);
        } catch (GameException exception) {
            return Session.ERROR + exception.getMessage();
        }
        game.playerUsedAction();
        return EMPTY_RETURN_MESSAGE;
    }

}
