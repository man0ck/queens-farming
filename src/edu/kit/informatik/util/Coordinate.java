package edu.kit.informatik.util;

import java.util.Objects;

/**
 * This class represents a two-dimensional coordinate.
 * It is used as a key to find a certain Tile on the game board.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */
public class Coordinate {
    /**
     * Provides a regex that is used to check if a provided argument can be used as a valid coordinate.
     * Note that the game characteristics only allow non-negative yComponents.
     */
    public static final String COORDINATE_REGEX = "-?0*\\d+ 0*\\d+";

    private final int xComponent;
    private final int yComponent;

    /**
     * The constructor of a coordinate.
     *
     * @param xComponent The xComponent of this two-dimensional coordinate
     * @param yComponent The yComponent of this two-dimensional coordinate
     */
    public Coordinate(int xComponent, int yComponent) {
        this.xComponent = xComponent;
        this.yComponent = yComponent;
    }

    /**
     * The equals method is used to check if two coordinate objects resemble the same two-dimensional point.
     *
     * @param coordinate Coordinate object to be checked
     * @return {@code true} to indicate that two coordinate object resemble the same point, {@code false} otherwise
     */
    @Override
    public boolean equals(Object coordinate) {
        if (coordinate == null) {
            return false;
        }
        if (coordinate == this) {
            return true;
        }
        if (coordinate.getClass() != this.getClass()) {
            return false;
        }
        Coordinate inputCoordinate = (Coordinate) coordinate;
        return this.xComponent == inputCoordinate.xComponent && this.yComponent == inputCoordinate.yComponent;
    }

    /**
     * Getter for the xComponent of this two-dimensional coordinate.
     *
     * @return xComponent
     */
    public int getXComponent() {
        return this.xComponent;
    }

    /**
     * Getter for the yComponent of this two-dimensional coordinate.
     *
     * @return yComponent
     */
    public int getYComponent() {
        return this.yComponent;
    }

    /**
     * Is overridden to enable comparing two coordinate objects as used in GameBoard
     *
     * @return hash-value
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.xComponent, this.yComponent);
    }
}
