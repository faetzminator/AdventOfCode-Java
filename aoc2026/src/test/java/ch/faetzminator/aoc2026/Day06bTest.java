package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;
import ch.faetzminator.aocutil.grid.Position;

public class Day06bTest extends PuzzleTest {

    @Test
    public void example() {
        final String input = "7-8\n" + "6-9,8\n" + "1-4,6\n" + "5-7,6,2\n" + "9-2,4\n" + "3-1\n" + "8-3";

        final Day06b puzzle = new Day06b();
        for (final String line : toList(input)) {
            puzzle.parseLine(line);
        }
        puzzle.addPosition("1", new Position(11, 20));
        puzzle.addPosition("2", new Position(10, 22));
        puzzle.addPosition("3", new Position(12, 20));
        Assertions.assertEquals("12,22", puzzle.getSolution("7"));
    }
}
