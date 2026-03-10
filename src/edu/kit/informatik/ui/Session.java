package edu.kit.informatik.ui;

import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.commands.Command;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * This class manages the game.
 * It initializes the game and manages the user input while the game is running.
 * It also stores constants that are used as messages given by the game.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */

public class Session {

    /**
     * This String is used as a prefix for all the error messages that may occur
     * during the game.
     */
    public static final String ERROR = "Error: ";

    private static final String ASCII_ART =
            "                           _.-^-._    .--.    " + System.lineSeparator()
                    + "                        .-'   _   '-. |__|    " + System.lineSeparator()
                    + "                       /     |_|     \\|  |    " + System.lineSeparator()
                    + "                      /               \\  |    " + System.lineSeparator()
                    + "                     /|     _____     |\\ |    " + System.lineSeparator()
                    + "                      |    |==|==|    |  |    " + System.lineSeparator()
                    + "  |---|---|---|---|---|    |--|--|    |  |    " + System.lineSeparator()
                    + "  |---|---|---|---|---|    |==|==|    |  |    " + System.lineSeparator()
                    + "^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^" + System.lineSeparator()
                    + "^^^^^^^^^^^^^^^ QUEENS FARMING ^^^^^^^^^^^^^^^" + System.lineSeparator()
                    + "^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^";

    private static final String HOW_MANY_PLAYERS = "How many players?";

    private static final String ENTER_NAME = "Enter the name of player %d:";

    private static final String INITIAL_GOLD = "With how much gold should each player start?";

    private static final String MAX_GOLD = "With how much gold should a player win?";

    private static final String SEED_PROMPT = "Please enter the seed used to shuffle the tiles:";

    private static final String INTEGER_TOO_SMALL = ERROR
            + "Expected an integer greater than or equal to %d, but got %s";

    private static final String WRONG_SEED_FORMAT = ERROR + "Seed must be an Integer-Value!";

    private static final String BLANK_GAME_PARAMETER = ERROR + "please enter a parameter.";

    private static final String FAILED_TO_CONVERT_TO_INTEGER = ERROR + "expected an integer value but got '%s'.";

    private static final String ILLEGAL_PLAYER_NAME = ERROR + "expected a name that matches [A-Za-z]+ but got '%s'.";

    private static final String ILLEGAL_COMMAND_SEPARATOR = ERROR
            + "commands use whitespace as separator and therefore can not end with whitespace!";

    private static final String COMMAND_NOT_FOUND = ERROR + "command '%s' not found!";

    private static final String VALID_NAME_REGEX = "[A-Za-z]+";

    private static final String NEXT_PLAYER = "It is %s's turn!";

    private static final String NO_ARGUMENTS = "";

    private static final String COMMAND_SEPARATOR = " ";

    private static final char CHAR_COMMAND_SEPARATOR = ' ';

    private static final int NON_NEGATIVE_INTEGER = 0;

    private static final int POSITIVE_INTEGER = 1;

    private static final String QUIT_GAME = "quit";

    private static final int NOT_INITIALIZED = -1;

    private final List<Command> commands;
    private final List<String> names;
    private final Evaluate evaluator;
    private QueensFarming game;

    private int playerCount;
    private int initialGold;
    private int maxGold;
    private long seed;
    private boolean gameReady;

    private final Scanner scanner = new Scanner(System.in);

    /**
     * The constructor for this Session.
     * Initializes the parameters needed to run the game as not initialized.
     */
    public Session() {
        this.commands = new ArrayList<>();
        this.names = new ArrayList<>();
        this.evaluator = new Evaluate();
        this.playerCount = NOT_INITIALIZED;
        this.initialGold = NOT_INITIALIZED;
        this.maxGold = NOT_INITIALIZED;
        this.gameReady = false;
    }

    /**
     * This method is used during the initialization phase of the game.
     * Takes in all the user input that is needed to specify the game
     * characteristics.
     */
    public void initialize() {
        print(ASCII_ART);
        print(HOW_MANY_PLAYERS);

        while (!gameReady) {
            String input = getUserInput();
            if (input.equals(QUIT_GAME)) {
                return;
            }
            if (playerCount == NOT_INITIALIZED) {
                initializePlayerCount(input);
            } else if (!namesInitialized()) {
                initializeNames(input);
            } else if (initialGold == NOT_INITIALIZED) {
                initializeInitialGold(input);
            } else if (maxGold == NOT_INITIALIZED) {
                initializeMaxGold(input);
            } else {
                initializeSeed(input);
            }
        }
        this.game = new QueensFarming(seed, initialGold, maxGold, names);
    }

    /**
     * Initializes the player count based on the user input.
     *
     * @param input string representing the player count
     */
    private void initializePlayerCount(String input) {
        if (validNumber(input, POSITIVE_INTEGER)) {
            this.playerCount = Integer.parseInt(input);
            print(String.format(ENTER_NAME, names.size() + 1));
        }
    }

    /**
     * Initializes a player name based on the user input.
     *
     * @param input string representing a player name
     */
    private void initializeNames(String input) {
        if (validName(input)) {
            this.names.add(input);
            if (this.names.size() < this.playerCount) {
                print(String.format(ENTER_NAME, this.names.size() + 1));
            } else {
                print(INITIAL_GOLD);
            }
        }
    }

    /**
     * Initializes the initial gold amount based on the user input.
     *
     * @param input string representing the initial gold amount
     */
    private void initializeInitialGold(String input) {
        if (validNumber(input, NON_NEGATIVE_INTEGER)) {
            this.initialGold = Integer.parseInt(input);
            print(MAX_GOLD);
        }
    }

    /**
     * Initializes the maximum gold amount to win the game based on the user input.
     *
     * @param input string representing the maximum gold amount
     */
    private void initializeMaxGold(String input) {
        if (validNumber(input, POSITIVE_INTEGER)) {
            this.maxGold = Integer.parseInt(input);
            print(SEED_PROMPT);
        }
    }

    /**
     * Initializes the seed used for randomness based on the user input.
     *
     * @param input string representing the seed
     */
    private void initializeSeed(String input) {
        try {
            this.seed = Integer.parseInt(input);
            this.gameReady = true;
        } catch (NumberFormatException _) {
            System.err.println(WRONG_SEED_FORMAT);
        }
    }

    /**
     * Checks if all player names have been initialized.
     *
     * @return {@code true} if all names are initialized, {@code false} otherwise
     */
    private boolean namesInitialized() {
        return this.names.size() == this.playerCount;
    }

    /**
     * Validates a name given by the player.
     *
     * @param input string representing a player name
     * @return {@code true} if the name applies to the demanded format of [A-Za-z]+,
     * {@code false} otherwise
     */
    private boolean validName(String input) {
        if (input.matches(VALID_NAME_REGEX))
            return true;
        else
            print(String.format(ILLEGAL_PLAYER_NAME, input));
        return false;
    }

    /**
     * Validates whether a given string represents an expected integer.
     *
     * @param input  string representing an integer
     * @param cutOff defines an inclusive lower boundary for accepted values
     * @return {@code true} if the given String meets the demanded requirements,
     * {@code false} otherwise
     */
    private boolean validNumber(String input, int cutOff) {
        int parsedNumber;
        try {
            parsedNumber = Integer.parseInt(input);
        } catch (NumberFormatException _) {
            print(String.format(FAILED_TO_CONVERT_TO_INTEGER, input));
            return false;
        }
        if (parsedNumber < cutOff) {
            print(String.format(INTEGER_TOO_SMALL, cutOff, input));
            return false;
        }
        return true;
    }

    /**
     * Entry point to the interactive part of the game Queens Farming.
     * Directs the user input towards the designated commands.
     * Prints the messages that occur while playing.
     */
    public void runGame() {
        String input;
        if (this.game == null) { // Detects if the game has been quit during initialization phase
            return;
        }

        print(System.lineSeparator() + String.format(NEXT_PLAYER, this.game.getCurrentPlayer().getName()));

        while (this.game.isGameRunning()) {
            input = getUserInput();
            print(processInput(input));
            print(evaluator.evaluate(game));
        }
        this.scanner.close();
    }

    /**
     * Reads the user input.
     * Only accepts non-blank strings.
     *
     * @return string that was given by the current player
     */
    private String getUserInput() {
        String input = "";
        while (input.isBlank()) {
            input = this.scanner.nextLine();
            if (input.isBlank()) {
                print(BLANK_GAME_PARAMETER);
            }
        }
        return input;
    }

    /**
     * Processes the given input by executing it on a command.
     *
     * @param input a non-blank string starting with the command name followed by
     *              the command arguments, all separated by whitespaces
     * @return string representing a game message if the command has been executed
     * successfully, otherwise an error message specifying what went wrong
     */
    private String processInput(String input) {
        if (input.charAt(input.length() - 1) == CHAR_COMMAND_SEPARATOR) {
            return ILLEGAL_COMMAND_SEPARATOR;
        }

        String[] inputCommand = input.split(COMMAND_SEPARATOR, 2);
        String commandName = inputCommand[0];
        Optional<Command> command = getExecutable(commandName);

        if (command.isEmpty()) {
            return String.format(COMMAND_NOT_FOUND, input);
        } else {
            String commandArguments = inputCommand.length != 1 ? inputCommand[1] : NO_ARGUMENTS;
            return command.get().run(this.game, commandArguments);
        }
    }

    /**
     * Tries to find a pre-specified command by its name.
     * All player commands must be added to the commands list before the start of
     * the game.
     *
     * @param commandName string used to identify the requested command
     * @return optional of Command or empty if no command could be found
     */
    private Optional<Command> getExecutable(String commandName) {
        for (Command command : this.commands) {
            if (commandName.equals(command.getCommandName())) {
                return Optional.of(command);
            }
        }
        return Optional.empty();
    }

    /**
     * Prints a given message.
     *
     * @param output string that is not blank
     */
    private void print(String output) {
        if (!output.isBlank()) {
            System.out.println(output);
        }
    }

    /**
     * Adds a Command-Object to the commands list.
     * All commands are added in the Main method during initialization.
     * The commands list contains all the commands that may be used during the game.
     *
     * @param command command object that implements the command interface
     */
    public void pushCommand(Command command) {
        this.commands.add(command);
    }
}
