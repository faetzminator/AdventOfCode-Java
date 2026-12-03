package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day03bTest extends PuzzleTest {

    @Test
    public void example() {
        final String input = "#...#\n" + ".....\n" + ".....\n" + ".....\n" + "#...#";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }
    @Test
    public void example2() {
        final String input = ".#...\n" + "....#\n" + ".....\n" + "#....\n" + "...#.";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }
    @Test
    public void example3() {
        final String input = "..#..\n" + ".....\n" + "#...#\n" + ".....\n" + "..#..";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }
    @Test
    public void example4() {
        final String input = "....#..\n" + ".......\n" + "#......\n" + ".......\n" + "......#\n" + ".......\n"
                + "..#....";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }

    @Test
    public void example5() {
        final String input = "#..#..#\n" + ".......\n" + ".......\n" + "#..#..#\n" + ".......\n" + ".......\n"
                + "#..#..#";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(6L, puzzle.getSolution());
    }
    @Test
    public void example6() {
        final String input = "..#....\n" + "....#..\n" + ".#....#\n" + "...#...\n" + "#....#.\n" + "..#....\n"
                + "....#..";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(6L, puzzle.getSolution());
    }

    @Test
    public void example7() {
        final String input = "#.###\n" + ".##.#\n" + "##.##\n" + ".#.#.\n" + ".##.#";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(5L, puzzle.getSolution());
    }
    @Test
    public void example8() {
        final String input = "#######\n" + "#######\n" + "#######\n" + "#######\n" + "#######\n" + "#######\n"
                + "#######";

        final Day03b puzzle = new Day03b();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(196L, puzzle.getSolution());
    }
}
