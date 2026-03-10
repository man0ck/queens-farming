package edu.kit.informatik.model;


import edu.kit.informatik.GameException;
import edu.kit.informatik.model.construct.Barn;
import edu.kit.informatik.model.construct.Field;
import edu.kit.informatik.model.construct.FieldType;
import edu.kit.informatik.model.construct.Tile;
import edu.kit.informatik.ui.Session;
import edu.kit.informatik.util.Coordinate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * This class models a GameBoard for the Game QueensFarming.
 * It implements the Board Interface that provides a variety of functionalities.
 * The board consists of Tiles that can be addressed using their coordinates.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class GameBoard implements Board {

    private static final String CROP_NOT_CONTAINED = "barn must contain at least one %s!";
    private static final String TILE_NOT_OWNED = Session.ERROR + "tile is currently not owned!";
    private static final int PRICE_MULTIPLIER = 10;
    private static final int BARN_X_COORDINATE = 0;
    private static final int BARN_Y_COORDINATE = 0;

    private final Map<Coordinate, Tile> board;
    private final Barn barn;

    private int greatestXCoordinate;
    private int smallestXCoordinate;
    private int greatestYCoordinate;
    private int smallestYCoordinate;

    /**
     * Constructor for the GameBoard.
     * Fills the board with the initial fields and creates a barn.
     */
    public GameBoard() {
        this.board = new HashMap<>();
        this.barn = new Barn();
        this.addTile(new Coordinate(BARN_X_COORDINATE, BARN_Y_COORDINATE), this.barn);
        this.addTile(new Coordinate(-1, 0), new Field(FieldType.GARDEN));
        this.addTile(new Coordinate(1, 0), new Field(FieldType.GARDEN));
        this.addTile(new Coordinate(0, 1), new Field(FieldType.FIELD));
    }

    @Override
    public void addTile(Coordinate coordinate, Tile tile) {
        this.board.put(coordinate, tile);
        this.greatestXCoordinate = Math.max(this.greatestXCoordinate, coordinate.getXComponent());
        this.smallestXCoordinate = Math.min(this.smallestXCoordinate, coordinate.getXComponent());
        this.greatestYCoordinate = Math.max(this.greatestYCoordinate, coordinate.getYComponent());
        this.smallestYCoordinate = Math.min(this.smallestYCoordinate, coordinate.getYComponent());
    }

    @Override
    public Optional<Tile> getTile(int column, int row) {
        return this.board.get(new Coordinate(column, row)) != null
                ? Optional.of(this.board.get(new Coordinate(column, row))) : Optional.empty();
    }

    @Override
    public int growFields() {
        int grownCrops = 0;
        for (Tile tile : this.board.values()) {
            if (tile.getType() != FieldType.BARN) {
                grownCrops += tile.nextRound();
            }
        }
        return grownCrops;
    }

    @Override
    public boolean spoilBarn() {
        return this.barn.nextRound() != 0;
    }


    @Override
    public void plant(Coordinate coordinate, Crop crop) throws GameException {
        if (!this.barn.contains(crop)) {
            throw new GameException(String.format(CROP_NOT_CONTAINED, crop));
        }
        if (this.board.get(coordinate) == null) {
            throw new GameException(TILE_NOT_OWNED);
        }
        this.board.get(coordinate).plant(crop);
        this.barn.remove(crop);
    }

    @Override
    public Crop harvest(Coordinate coordinate, int amount) throws GameException {
        if (this.board.get(coordinate) == null) {
            throw new GameException(TILE_NOT_OWNED);
        }
        Crop crop = this.board.get(coordinate).getCurrentCrop();
        this.board.get(coordinate).harvest(amount);
        this.barn.store(crop, amount);
        return crop;
    }

    @Override
    public boolean fieldAvailable(Coordinate coordinate) {
        if (this.board.containsKey(coordinate)) {
            return false;
        }
        Coordinate[] connectingNeighbours = new Coordinate[]{
                new Coordinate(coordinate.getXComponent() - 1, coordinate.getYComponent()),
                new Coordinate(coordinate.getXComponent() + 1, coordinate.getYComponent()),
                new Coordinate(coordinate.getXComponent(), coordinate.getYComponent() - 1)
        };

        for (Coordinate neighbour : connectingNeighbours) {
            if (this.board.containsKey(neighbour)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getTilePrice(Coordinate coordinate) {
        return (Math.abs(coordinate.getXComponent() - BARN_X_COORDINATE)
                + Math.abs(coordinate.getYComponent() - BARN_Y_COORDINATE) - 1) * PRICE_MULTIPLIER;
    }

    @Override
    public Barn getBarn() {
        return this.barn;
    }

    @Override
    public int getSmallestYCoordinate() {
        return smallestYCoordinate;
    }

    @Override
    public int getGreatestYCoordinate() {
        return greatestYCoordinate;
    }

    @Override
    public int getSmallestXCoordinate() {
        return smallestXCoordinate;
    }

    @Override
    public int getGreatestXCoordinate() {
        return greatestXCoordinate;
    }
}
