package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day07Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "A is at 10606,13707\n" + "B is +17,-161 from A\n" + "C is -91,+60 from D\n"
                + "E is at 10379,13888\n" + "G is +0,-0 from H\n" + "SHOVEL is between F and C\n"
                + "F is at 9960,13817\n" + "D is between E and B";

        final Day07 puzzle = new Day07();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals("10185,13797", puzzle.getSolution());
    }
}
