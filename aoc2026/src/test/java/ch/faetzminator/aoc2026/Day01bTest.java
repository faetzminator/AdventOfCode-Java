package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day01bTest extends PuzzleTest {

    @Test
    public void example() {
        final Day01b puzzle = new Day01b();
        Assertions.assertEquals(-2L, puzzle.getSolution());
    }
}
