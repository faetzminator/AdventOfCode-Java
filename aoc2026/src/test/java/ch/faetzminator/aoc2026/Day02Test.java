package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day02Test extends PuzzleTest {

    @Test
    public void example() {
        final Day02 puzzle = new Day02();
        puzzle.parseLine("obbvb");
        Assertions.assertEquals(16L, puzzle.getSolution());
    }

    @Test
    public void example2() {
        final Day02 puzzle = new Day02();
        puzzle.parseLine("roygbv");
        Assertions.assertEquals(11L, puzzle.getSolution());
    }

    @Test
    public void example3() {
        final Day02 puzzle = new Day02();
        puzzle.parseLine("vbgyor");
        Assertions.assertEquals(30L, puzzle.getSolution());
    }

    @Test
    public void example4() {
        final Day02 puzzle = new Day02();
        puzzle.parseLine("vvvvvv");
        Assertions.assertEquals(35L, puzzle.getSolution());
    }
}
