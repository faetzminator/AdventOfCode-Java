package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day01Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "57\n" + "57\n" + "55\n" + "57\n" + "76\n" + "78\n" + "57\n" + "45\n" + "43\n" + "78\n"
                + "43\n" + "76\n" + "43\n" + "78\n" + "57\n" + "45\n" + "57\n" + "76\n" + "43\n" + "43\n" + "76";

        final Day01 puzzle = new Day01();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals(186276L, puzzle.getSolution());
    }
}
