package edu.kit.informatik;

import edu.kit.informatik.ui.Session;
import edu.kit.informatik.ui.commands.Buy;
import edu.kit.informatik.ui.commands.End;
import edu.kit.informatik.ui.commands.Harvest;
import edu.kit.informatik.ui.commands.Plant;
import edu.kit.informatik.ui.commands.Quit;
import edu.kit.informatik.ui.commands.Sell;
import edu.kit.informatik.ui.commands.Show;


/**
 * Main class for the first final exam.
 * Contains the main entry point into the program simulating the game Queens Farming.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public final class Main {

    private static final String NO_ARGUMENTS_EXPECTED = "Error: did not expect any arguments!";
    private static final String UTILITY_CLASS_INSTANTIATION = "Error: utility class cannot be instantiated!";

    /**
     * Private constructor to avoid instantiation of this utility class.
     */
    private Main() throws IllegalStateException {
        throw new IllegalStateException(UTILITY_CLASS_INSTANTIATION);
    }

    /**
     * Entry point to the program.
     * Creates a new Session, that is managing the game.
     * Pushes all commands that may be used by players during the game.
     *
     * @param args allows no arguments, accepts only an empty String Array.
     */
    public static void main(String[] args) {
        if (args.length != 0) {
            System.err.println(NO_ARGUMENTS_EXPECTED);
            return;
        }

        Session session = new Session();

        session.pushCommand(new Plant());
        session.pushCommand(new Show());
        session.pushCommand(new Harvest());
        session.pushCommand(new Buy());
        session.pushCommand(new Sell());
        session.pushCommand(new Quit());
        session.pushCommand(new End());

        session.initialize();
        session.runGame();
    }
}
