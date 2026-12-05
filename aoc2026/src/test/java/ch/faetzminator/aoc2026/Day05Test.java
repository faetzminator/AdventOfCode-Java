package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day05Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";

        final Day05 puzzle = new Day05();
        puzzle.parseLine(input);
        Assertions.assertEquals(4268L, puzzle.getSolution());
    }
}
