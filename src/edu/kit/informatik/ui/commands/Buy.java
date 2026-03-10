package edu.kit.informatik.ui.commands;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Crop;
import edu.kit.informatik.model.Player;
import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.Session;
import edu.kit.informatik.util.Coordinate;

import java.util.Optional;
import java.util.regex.Pattern;


/**
 * Class that represents an executable that is used to execute the buy command.
 * Players can either buy a vegetable or buy new land.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Buy implements Command {
    private static final String COMMAND_NAME = "buy";
    private static final String BUY_CONFIRMATION = "You have bought a %s for %s gold.";
    private static final String BUY_VEGETABLE_REGEX = "^vegetable " + Crop.getValidCropRegex() + "$";
    private static final String BUY_LAND_REGEX = "^land " + Coordinate.COORDINATE_REGEX + "$";
    private static final int X_COORDINATE_INDEX = 1;
    private static final int Y_COORDINATE_INDEX = 2;
    private static final int CROP_NAME_INDEX = 1;

    /**
     * Getter for this command name. Is used to match the user input to the buy command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the arguments match the required pattern for the buy command.
     * Executes the according buy command if they do.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace
     *                         example1: "vegetable carrot"  example2: "land -3 5"
     * @return String that confirms a vegetable or new land has been purchased if the command was executed successfully
     * otherwise returns an error message
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (Pattern.compile(BUY_VEGETABLE_REGEX).matcher(commandArguments).matches()) {
            return executeBuyVegetable(game, commandArguments.split(ARGUMENT_SEPARATOR));
        } else if (Pattern.compile(BUY_LAND_REGEX).matcher(commandArguments).matches()) {
            return executeBuyLand(game, commandArguments.split(ARGUMENT_SEPARATOR));
        } else
            return String.format(INVALID_ARGUMENTS, COMMAND_NAME);
    }

    private String executeBuyLand(QueensFarming game, String[] input) {
        String fieldType;

        Optional<Coordinate> optionalCoordinate
                = Command.parseCoordinate(input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        if (optionalCoordinate.isEmpty()) {
            return String.format(INVALID_COORDINATE, input[X_COORDINATE_INDEX], input[Y_COORDINATE_INDEX]);
        }
        Coordinate coordinate = optionalCoordinate.get();

        try {
            fieldType = game.getCurrentPlayer().buyLand(coordinate);
        } catch (GameException exception) {
            return Session.ERROR + exception.getMessage();
        }
        game.playerUsedAction();
        return String.format(BUY_CONFIRMATION, fieldType, game.getCurrentPlayer().getBoard().getTilePrice(coordinate));
    }

    private String executeBuyVegetable(QueensFarming game, String[] input) {
        Player player = game.getCurrentPlayer();
        int price;
        try {
            price = player.buyVegetable(Crop.getByName(input[CROP_NAME_INDEX]));
        } catch (GameException exception) {
            return Session.ERROR + exception.getMessage();
        }
        game.playerUsedAction();
        return String.format(BUY_CONFIRMATION, input[CROP_NAME_INDEX], price);
    }
}
