package edu.kit.informatik;

/**
 * Provides an exception that might occur while playing the game.
 * Occurs when a syntactically correct command is executed on an incompatible state of game.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class GameException extends IllegalArgumentException {

    /**
     * Creates a new Exception with the give error message.
     *
     * @param message the message that specifies where and why this exception occurred.
     */
    public GameException(final String message) {
        super(message);
    }
}
