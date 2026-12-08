package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day06Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "7-8\n" + "6-9,8\n" + "1-4,6\n" + "5-7,6,2\n" + "9-2,4\n" + "3-1\n" + "8-3";

        final Day06 puzzle = new Day06();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals(6L, puzzle.getSolution());
    }
}
