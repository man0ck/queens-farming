package edu.kit.informatik.model;

import edu.kit.informatik.model.construct.Field;
import edu.kit.informatik.model.construct.FieldType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * This class represents the Stack that stores all the available Fields
 * that can be purchased by the players during the game.
 * Once it is created, players can only draw a Field from its top.
 *
 * @author Manuel Ockenfuss
 * @version 1.0
 */

public class Stack {
    private final List<Field> fieldsStack;

    /**
     * Constructor for this stack.
     * First all the fields that will be available during the game are added to a list.
     * The List is then shuffled.
     *
     * @param seed        unique seed that is used to randomly shuffle this List of Fields.
     * @param playerCount the amount of players in the game influences the amount of
     *                    available fields of each type.
     */
    public Stack(long seed, int playerCount) {
        this.fieldsStack = new ArrayList<>();

        for (FieldType type : FieldType.values()) {
            for (int i = 0; i < type.getStackOccurrences() * playerCount; i++) {
                fieldsStack.add(new Field(type));
            }
        }
        Collections.shuffle(this.fieldsStack, new Random(seed));
    }

    /**
     * This method is used to draw a field from the top of the fields stack.
     *
     * @return Field of a random FieldType
     */
    public Field drawField() {
        return this.fieldsStack.removeFirst();
    }

    /**
     * This method is used to test if the fields stack is empty.
     *
     * @return {@code true} if the fieldsStack contains no more field, {@code false} otherwise
     */
    public boolean isEmpty() {
        return fieldsStack.isEmpty();
    }

}
