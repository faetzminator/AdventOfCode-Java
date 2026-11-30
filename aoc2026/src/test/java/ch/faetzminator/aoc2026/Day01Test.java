package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day01Test extends PuzzleTest {

    @Test
    public void example() {
        final Day01 puzzle = new Day01();
        Assertions.assertEquals(-1L, puzzle.getSolution());
    }
}
