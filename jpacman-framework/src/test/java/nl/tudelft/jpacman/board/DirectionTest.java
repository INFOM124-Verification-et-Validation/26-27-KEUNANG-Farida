package nl.tudelft.jpacman.board;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * A very simple (and not particularly useful)
 * test class to have a starting point where to put tests.
 *
 * @author Arie van Deursen
 */
class DirectionTest {

    /**
     * Do we get the correct delta when moving north?
     */
    @Test
    void testNorth() {
        // Arrange
        Direction north = Direction.NORTH;

        //Act
        int deltaX = north.getDeltaX();
        int deltaY = north.getDeltaY();

        //Assert
        assertThat(deltaX).isEqualTo(0);
        assertThat(deltaY).isEqualTo(-1);

    }

    @Test
    void testSouth() {
        //Arrange
        Direction south = Direction.SOUTH;

        //Act
        int deltaX = south.getDeltaX();
        int deltaY = south.getDeltaY();

        //Assert
        assertThat(deltaX).isEqualTo(0);
        assertThat(deltaY).isEqualTo(1);

    }

    @Test
    void testEast() {
        //Arrange
        Direction east = Direction.EAST;

        //Act
        int deltaX = east.getDeltaX();
        int deltaY = east.getDeltaY();

        //Assert
        assertThat(deltaX).isEqualTo(1);
        assertThat(deltaY).isEqualTo(0);
    }

    @Test
    void testWest() {
        //Arrange
        Direction west = Direction.WEST;

        //Act
        int deltaX = west.getDeltaX();
        int deltaY = west.getDeltaY();

        //Assert
        assertThat(deltaX).isEqualTo(-1);
        assertThat(deltaY).isEqualTo(0);
    }
}
