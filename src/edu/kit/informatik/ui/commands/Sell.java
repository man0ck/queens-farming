package edu.kit.informatik.ui.commands;

import edu.kit.informatik.GameException;
import edu.kit.informatik.model.Crop;
import edu.kit.informatik.model.Player;
import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.Session;

import java.util.regex.Pattern;

/**
 * Class that represents an executable that is used to execute the sell command.
 * Players can sell crops that are stored in their barn to earn gold.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Sell implements Command {
    private static final String COMMAND_NAME = "sell";
    private static final String SELL_ALL_PARAMETER = "all";
    private static final String CROPS_REGEX = "^" + Crop.getValidCropRegex() + "( " + Crop.getValidCropRegex() + ")*$";
    private static final String VEGETABLE_SINGULAR = "vegetable";
    private static final String VEGETABLE_PLURAL = "vegetables";
    private static final String SELLING_CONFIRMATION = "You have sold %d %s for %d gold.";

    /**
     * Getter for this command name. Is used to match the user input to the sell command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the provided arguments match the required pattern for the sell command.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         expected format: "sell all" or "sell carrot tomato carrot salad ..."
     * @return String that confirms that a certain amount of vegetables has been sold for a certain amount of gold,
     * if the command was executed successfully, otherwise an error message.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (commandArguments.equals(SELL_ALL_PARAMETER)) {
            return executeSellAll(game);
        }
        if (Pattern.compile(CROPS_REGEX).matcher(commandArguments).matches()) {
            return executeSellCrops(game, commandArguments.split(ARGUMENT_SEPARATOR));
        }
        if (commandArguments.isEmpty()) {
            return executeSellCrops(game, new String[]{});
        }
        return String.format(INVALID_ARGUMENTS, COMMAND_NAME);
    }

    private String executeSellAll(QueensFarming game) {
        Player player = game.getCurrentPlayer();
        int soldAmount = player.getBoard().getBarn().getCropCount();
        int goldEarned = player.sellAllCrops();
        game.playerUsedAction();
        String vegetableFormatByAmount = soldAmount == 1 ? VEGETABLE_SINGULAR : VEGETABLE_PLURAL;
        return String.format(SELLING_CONFIRMATION, soldAmount, vegetableFormatByAmount, goldEarned);
    }

    private String executeSellCrops(QueensFarming game, String[] input) {
        Player player = game.getCurrentPlayer();
        int goldEarned;
        Crop[] crops = new Crop[input.length];
        for (int i = 0; i < input.length; i++) {
            crops[i] = Crop.getByName(input[i]);
        }
        try {
            goldEarned = player.sellCrops(crops);
        } catch (GameException exception) {
            return Session.ERROR + exception.getMessage();
        }
        game.playerUsedAction();
        String vegetableFormatByAmount = input.length == 1 ? VEGETABLE_SINGULAR : VEGETABLE_PLURAL;
        return String.format(SELLING_CONFIRMATION, input.length, vegetableFormatByAmount, goldEarned);
    }
}
