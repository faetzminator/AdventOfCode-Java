package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day04Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "rgbrgbrgbr\n" + "?rv\n" + "o??v???y\n" + "??bg?v??\n" + "??b?????\n" + "???";

        final Day04 puzzle = new Day04();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals(16L, puzzle.getSolution());
    }
}
