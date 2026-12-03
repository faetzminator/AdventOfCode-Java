package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day03Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "#...#\n" + ".....\n" + ".....\n" + ".....\n" + "#...#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }

    @Test
    public void example2() {
        final String input = ".#..#\n" + ".....\n" + ".....\n" + ".#..#\n" + ".....";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }

    @Test
    public void example3() {
        final String input = ".....\n" + ".....\n" + ".##..\n" + ".##..\n" + ".....";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }

    @Test
    public void example4() {
        final String input = "#.###\n" + ".##.#\n" + "##.##\n" + ".#.#.\n" + ".##.#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(1L, puzzle.getSolution());
    }

    @Test
    public void example5() {
        final String input = "#..#\n" + ".##.\n" + ".##.\n" + "#..#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(2L, puzzle.getSolution());
    }

    @Test
    public void example6() {
        final String input = "#...#\n" + ".....\n" + "..#.#\n" + ".....\n" + "#.#.#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(2L, puzzle.getSolution());
    }

    @Test
    public void example7() {
        final String input = "#...#..\n" + ".......\n" + "..#...#\n" + ".......\n" + "#...#..\n" + ".......\n"
                + "..#...#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(2L, puzzle.getSolution());
    }

    @Test
    public void example8() {
        final String input = ".##..\n" + ".##.#\n" + ".....\n" + "#.##.\n" + "..##.";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(2L, puzzle.getSolution());
    }

    @Test
    public void example9() {
        final String input = "#.#.#\n" + ".....\n" + "#.#.#\n" + ".....\n" + "#.#.#";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(5L, puzzle.getSolution());
    }

    @Test
    public void example10() {
        final String input = "#####\n" + "#####\n" + "#####\n" + "#####\n" + "#####";

        final Day03 puzzle = new Day03();
        puzzle.parseLines(toList(input));
        Assertions.assertEquals(30L, puzzle.getSolution());
    }
}
