package edu.kit.informatik.ui.commands;

import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.Session;
import edu.kit.informatik.util.Coordinate;

import java.util.Optional;

/**
 * All executables that may be called by a player during the game must implement this Interface.
 * It also defines common error messages.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public interface Command {

    /**
     * This message is used by commands that do not give any output if executed successfully.
     */
    String EMPTY_RETURN_MESSAGE = "";

    /**
     * This message indicates that the given arguments do not match the format expected by the specific command.
     */
    String INVALID_ARGUMENTS = Session.ERROR + "invalid arguments for command '%s'!";

    /**
     * This message indicates that a command that does not expect any arguments was called using arguments
     */
    String NO_ARGUMENTS_EXPECTED = Session.ERROR + "command %s does not take any arguments!";

    /**
     * This message indicates that the provided arguments do not match the demanded format of a valid coordinate.
     */
    String INVALID_COORDINATE = Session.ERROR + "invalid coordinate (%s, %s)!";

    /**
     * This message indicates that a given argument does not represent a valid Integer.
     */
    String INTEGER_EXPECTED = Session.ERROR + "expected an Integer value but got %s!";

    /**
     * All command arguments should be separated by this String, in order to process them.
     */
    String ARGUMENT_SEPARATOR = " ";

    /**
     * Tries to apply the given arguments to the command.
     * Therefore, tests if the given arguments fit the command specific requirements.
     * If they do, another method that changes the state of the game accordingly will be called.
     *
     * @param game             The game instance of QueensFarming, that shall be altered by the calling of the command
     * @param commandArguments String containing the arguments that were given by the player. Separated by a whitespace
     * @return confirmation of the successful execution, otherwise an error message
     */
    String run(QueensFarming game, String commandArguments);

    /**
     * Getter for the Name of the specific command, used to match an executable to a user input.
     *
     * @return the constant command name
     */
    String getCommandName();

    /**
     * Parses raw integer components into a {@link Coordinate} object.
     * This method validates whether the provided components constitute a
     * valid coordinate system state (e.g., within bounds).
     *
     * @param xComponent The horizontal axis value.
     * @param yComponent The vertical axis value.
     * @return An {@link Optional} containing the {@code Coordinate} if the input is valid;
     * {@code Optional.empty()} otherwise.
     */
    static Optional<Coordinate> parseCoordinate(String xComponent, String yComponent) {
        try {
            Coordinate coordinate = new Coordinate(Integer.parseInt(xComponent), Integer.parseInt(yComponent));
            return Optional.of(coordinate);
        } catch (NumberFormatException _) {
            return Optional.empty();
        }
    }
}
