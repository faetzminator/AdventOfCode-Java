package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day09Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "...#..\n" + "......\n" + "F...F.\n" + "L..7..\n" + "......\n" + "...#..";

        final Day09 puzzle = new Day09();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(290521L, puzzle.getSolution());
    }
}
