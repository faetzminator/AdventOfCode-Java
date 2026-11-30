package ch.faetzminator.aoc2026;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.Timer;

public class Day01b {

    public static void main(final String[] args) {
        final Day01b puzzle = new Day01b();
        final Timer timer = PuzzleUtil.start();
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    public long getSolution() {
        return -2L;
    }
}
