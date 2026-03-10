package edu.kit.informatik.ui;

import edu.kit.informatik.model.Player;
import edu.kit.informatik.model.QueensFarming;
import edu.kit.informatik.ui.commands.Command;

import java.util.List;

/**
 * This class provides an Evaluator, that is used to update the game after each player Command.
 * It also holds constants that are used to build the messages that are given by the game.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Evaluate {

    private static final String NEXT_PLAYER_MESSAGE = "It is %s's turn!";
    private static final String GROW_MESSAGE_SINGULAR = "%d vegetable has grown since your last turn.";
    private static final String GROW_MESSAGE_PLURAL = "%d vegetables have grown since your last turn.";
    private static final String VEGETABLES_HAVE_SPOILED = "The vegetables in your barn are spoiled.";
    private static final String PLAYER_TABLE_FORMAT = "Player %d (%s): %d";
    private static final String ONE_WINNER_MESSAGE = "%s has won!";
    private static final String WINNER_NAME_SEPARATOR = ", ";
    private static final String LAST_WINNER_SEPARATOR = " and ";
    private static final String WINNER_ANNOUNCEMENT = " have won!";

    /**
     * This method is always called after a given player input was processed.
     * It evaluates the current state of the game and provides messages to direct the user interaction.
     * It also checks if the game has stopped and in this case displays the end state of the game.
     *
     * @param game instance of QueensFarming that is evaluated.
     * @return String that contains a game message if the last player action triggered one.
     */
    public String evaluate(QueensFarming game) {
        if (!game.evaluate()) {
            return Command.EMPTY_RETURN_MESSAGE;
        }

        if (!game.isGameRunning()) {
            return displayWinningPlayers(game);
        }

        StringBuilder nextPlayerMessage = new StringBuilder(System.lineSeparator());
        nextPlayerMessage.append(String.format(NEXT_PLAYER_MESSAGE, game.getCurrentPlayer().getName()));
        int grownVegetables = game.getCurrentPlayer().getGrownVegetables();
        if (grownVegetables != 0) {
            nextPlayerMessage.append(System.lineSeparator());
            String growMessageByAmount = grownVegetables == 1 ? GROW_MESSAGE_SINGULAR : GROW_MESSAGE_PLURAL;
            nextPlayerMessage.append(String.format(growMessageByAmount, grownVegetables));
        }
        if (game.getCurrentPlayer().isBarnSpoiled()) {
            nextPlayerMessage.append(System.lineSeparator());
            nextPlayerMessage.append(VEGETABLES_HAVE_SPOILED);
        }
        return nextPlayerMessage.toString();
    }

    /**
     * This method is called by the evaluate method, if the game stopped.
     * It builds the String representation of the final game state, that contains all players and announces the winners.
     *
     * @param game instance of QueensFarming that has stopped running and is to be evaluated.
     * @return Display of the final game state as specified by the task.
     */
    private String displayWinningPlayers(QueensFarming game) {
        StringBuilder winningDisplay = new StringBuilder();
        for (int id = 0; id < game.getPlayerCount(); id++) {
            Player player = game.getPlayerById(id);
            winningDisplay.append(String.format(PLAYER_TABLE_FORMAT, id + 1, player.getName(), player.getGold()));
            winningDisplay.append(System.lineSeparator());
        }

        List<String> winnerNames = game.getWinnerList();

        if (winnerNames.size() == 1) {
            winningDisplay.append(String.format(ONE_WINNER_MESSAGE, winnerNames.getFirst()));
            return winningDisplay.toString();
        }

        for (int i = 0; i < winnerNames.size() - 2; i++) {
            winningDisplay.append(winnerNames.get(i)).append(WINNER_NAME_SEPARATOR);
        }
        winningDisplay.append(winnerNames.get(winnerNames.size() - 2)).append(LAST_WINNER_SEPARATOR);
        winningDisplay.append(winnerNames.getLast()).append(WINNER_ANNOUNCEMENT);
        return winningDisplay.toString();
    }
}
