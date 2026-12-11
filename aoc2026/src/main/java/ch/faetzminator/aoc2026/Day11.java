package ch.faetzminator.aoc2026;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day11 {

    public static void main(final String[] args) {
        final Day11 puzzle = new Day11();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private long state = 2026L;

    private final static Pattern LINE_PATTERN = Pattern
            .compile("acc = (acc|-?\\d+) ([+-]) (acc|-?\\d+)(?: if acc ([<>]) (-?\\d+))?");

    private long parseValue(final String value) {
        return "acc".equals(value) ? state : Long.parseLong(value);
    }

    public void parseLine(final String line) {
        final Matcher matcher = LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " + line);
        }
        final long a = parseValue(matcher.group(1));
        final long b = parseValue(matcher.group(3));

        boolean skip = false;
        if (matcher.group(4) != null) {
            final long expected = Long.parseLong(matcher.group(5));
            final boolean smallerThan = matcher.group(4).equals("<");
            skip = (smallerThan && state >= expected) || (!smallerThan && state <= expected);
        }
        if (!skip) {
            state = "+".equals(matcher.group(2)) ? a + b : a - b;
        }
    }

    public long getSolution() {
        return state;
    }
}
