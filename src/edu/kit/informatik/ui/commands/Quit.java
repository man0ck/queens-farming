package edu.kit.informatik.ui.commands;

import edu.kit.informatik.model.QueensFarming;

/**
 * Class that represents an executable that is used to execute the quit command.
 * By using this command players can terminate the current game.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Quit implements Command {
    private static final String COMMAND_NAME = "quit";

    /**
     * Getter for this command name. Is used to match the user input to the quit command.
     *
     * @return name of this command
     */
    @Override
    public String getCommandName() {
        return COMMAND_NAME;
    }

    /**
     * Tests if the command has been called using any arguments.
     * Note that the game will only be terminated if the quit command is called without any arguments.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command.
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace.
     *                         Expects an empty String
     * @return Empty String if the game has been terminated, otherwise an error message.
     */
    @Override
    public String run(QueensFarming game, String commandArguments) {
        if (!commandArguments.isEmpty()) {
            return String.format(NO_ARGUMENTS_EXPECTED, COMMAND_NAME);
        }
        game.stopGame();
        return EMPTY_RETURN_MESSAGE;
    }
}
