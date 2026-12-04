package ch.faetzminator.aoc2026;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.faetzminator.aoctestutil.PuzzleTest;

public class Day04bTest extends PuzzleTest {

    @Test
    public void example() {
        final String input = "rro??\n" + "?g\n" + "?g???\n" + "??r?????\n" + "??g?\n" + "??\n" + "yy?v?o\n" + "???v\n"
                + "b?g??\n" + "?y??v?or\n" + "????r?o\n" + "??\n" + "?????\n" + "?r??v?r";

        final Day04b puzzle = new Day04b();
        puzzle.parseLine(input.replaceAll("\\n", ""));
        Assertions.assertEquals(16L, puzzle.getSolution());
    }
}
