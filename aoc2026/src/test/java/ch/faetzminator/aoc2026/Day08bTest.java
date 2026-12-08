package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day08bTest extends PuzzleTest {

    @Test
    public void example() {
        final String input = "Seed: abcde\n" + "Password start: 60\n" + "Password length: 8";

        final Day08b puzzle = new Day08b();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        Assertions.assertEquals("edebcaac", puzzle.getSolution());
    }
}
