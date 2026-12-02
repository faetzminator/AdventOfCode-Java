package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day02bTest extends PuzzleTest {

    @Test
    public void example() {
        final Day02b puzzle = new Day02b();
        puzzle.parseLine("rybryb");
        Assertions.assertEquals(32L, puzzle.getSolution());
    }

    @Test
    public void example2() {
        final Day02b puzzle = new Day02b();
        puzzle.parseLine("vrvbvg");
        Assertions.assertEquals(33L, puzzle.getSolution());
    }

    @Test
    public void example3() {
        final Day02b puzzle = new Day02b();
        puzzle.parseLine("groovyyoyo");
        Assertions.assertEquals(55L, puzzle.getSolution());
    }

    @Test
    public void example4() {
        final Day02b puzzle = new Day02b();
        puzzle.parseLine("roygbvroygbvroygbv");
        Assertions.assertEquals(103L, puzzle.getSolution());
    }
}
