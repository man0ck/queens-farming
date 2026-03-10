package edu.kit.informatik.ui.commands;

import edu.kit.informatik.model.QueensFarming;

/**
 * Class that represents an executable that is used to execute the "end turn" command.
 * Players can skip their two available actions by using this command.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class End implements Command {
    private static final String COMMAND_NAME = "end";
    private static final String END_TURN_ARGUMENT = "turn";

    /**
     * Getter for this command name. Is used to match the user input to the "end turn" command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Ends the current players turn.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         The only accepted argument for this command is "turn".
     * @return empty String if the command was executed successfully, otherwise an error message.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (!commandArguments.equals(END_TURN_ARGUMENT)) {
            return String.format(INVALID_ARGUMENTS, COMMAND_NAME);
        }
        game.playerUsedAction();
        game.playerUsedAction();
        return EMPTY_RETURN_MESSAGE;
    }
}
