package ch.faetzminator.aoc2026;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day02 {

    public static void main(final String[] args) {
        final Day02 puzzle = new Day02();
        final String line = ScannerUtil.readNonBlankLine();
        final Timer timer = PuzzleUtil.start();
        puzzle.parseLine(line);
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private static final String POSITIONS = "roygbv";
    private int position = 0;
    private long distance = 0L;

    private static int getDistance(final int position, final int nextPosition) {
        return Math.floorMod(nextPosition - position - 1, POSITIONS.length()) + 1;
    }

    public void parseLine(final String input) {
        for (final int next : input.toCharArray()) {
            final int nextPos = POSITIONS.indexOf(next);
            if (nextPos == -1) {
                throw new IllegalArgumentException("unknown input: " + (char) next);
            }
            distance += getDistance(position, nextPos);
            position = nextPos;
        }
    }

    public long getSolution() {
        return distance;
    }
}
