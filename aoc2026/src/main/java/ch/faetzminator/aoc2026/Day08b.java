package ch.faetzminator.aoc2026;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day08b {

    public static void main(final String[] args) {
        final Day08b puzzle = new Day08b();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final String solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private static final Pattern SEED_LINE_PATTERN = Pattern.compile("Seed: (.+)");
    private static final Pattern START_LINE_PATTERN = Pattern.compile("Password start: (\\d+)");
    private static final Pattern LENGTH_LINE_PATTERN = Pattern.compile("Password length: (\\d+)");

    private String seed = "---";
    private long start = 1L;
    private int length = 0;

    public void parseLine(final String line) {
        Matcher matcher = SEED_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            seed = matcher.group(1);
            return;
        }
        matcher = START_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            start = 100000000000000L + Long.parseLong(matcher.group(1));
            return;
        }
        matcher = LENGTH_LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " + line);
        }
        length = Integer.parseInt(matcher.group(1));
    }

    private char charAt(long index) {
        while (index >= seed.length()) {
            final long mathIndex = index - seed.length() + 1;
            final long solution = (long) Math.ceil((Math.sqrt(8 * mathIndex + 1) - 1) / 2d);
            final long endsAt = solution * (solution + 1) / 2;
            index = solution + (endsAt - mathIndex) - 1;
        }
        return seed.charAt((int) index);
    }

    public String getSolution() {
        final StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(charAt(start - 1 + i));
        }
        return password.toString();
    }
}
