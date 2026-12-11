package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day10Test extends PuzzleTest {

    @Test
    public void example() {
        final String input = "###################\n" + "#@#...#@....#@....#\n" + "#.#.#.#.###.#.#####\n"
                + "#...#.#.#.#.#.#...#\n" + "#.#####.#.#.#.#.#.#\n" + "#....S#...#S#...#S#\n" + "###################\n"
                + "\n" + "#########################\n" + "#@..#.#@....#@..#.#@....#\n" + "#.###.#.#####.#.#.#####.#\n"
                + "#.....#.#...#.#.#.#.#...#\n" + "#####.#.#.###.###.#.#.###\n" + "#....S#....S#....S#....S#\n"
                + "#########################\n" + "\n" + "#########################\n" + "#@..#...#@....#.#@......#\n"
                + "#.#.#.#.#.#####.#.#.#####\n" + "#.#...#.#.#.....#.#.....#\n" + "#.#######.#.###.#.#####.#\n"
                + "#...#...#.#...#.#.#...#.#\n" + "#.#.#.###.###.#.#.###.#.#\n" + "#.#....S#.....#S#...#..S#\n"
                + "#########################";

        final Day10 puzzle = new Day10();
        for (final String block : toBlocks(input)) {
            puzzle.parseLines(toList(block));
        }
        Assertions.assertEquals(48384L, puzzle.getSolution());
    }
}
