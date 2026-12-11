package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day11Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "acc = acc + 48 if acc < 460\n" + "acc = 1538 - acc\n" + "acc = 2109 - acc if acc > 1055\n"
                + "acc = acc + 513\n" + "acc = acc + -8 if acc > 1554\n" + "acc = 3937 - acc\n"
                + "acc = 4773 - acc if acc > 2385\n" + "acc = acc + 1 if acc > 2380\n"
                + "acc = 4765 - acc if acc < 2382\n" + "acc = acc + -1 if acc < 2384\n"
                + "acc = 4769 - acc if acc < 2385\n" + "acc = acc + -359";

        final Day11 puzzle = new Day11();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals(3545L, puzzle.getSolution());
    }
}
