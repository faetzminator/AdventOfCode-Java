package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day05bTest extends PuzzleTest {

    @Test
    public void example() {
        final String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";

        final Day05b puzzle = new Day05b();
        puzzle.parseLine(input);
        Assertions.assertEquals(35332647L, puzzle.getSolution());
    }
}
