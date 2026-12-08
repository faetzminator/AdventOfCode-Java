package ch.faetzminator.aoc2026;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day08 {

    public static void main(final String[] args) {
        final Day08 puzzle = new Day08();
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
    private int start = 1;
    private int length = 0;

    public void parseLine(final String line) {
        Matcher matcher = SEED_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            seed = matcher.group(1);
            return;
        }
        matcher = START_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            start = Integer.parseInt(matcher.group(1));
            return;
        }
        matcher = LENGTH_LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " + line);
        }
        length = Integer.parseInt(matcher.group(1));
    }

    public String getSolution() {
        final StringBuilder seed = new StringBuilder(this.seed);
        int position = 0;
        while (seed.length() < (start + length - 1)) {
            for (int i = 0; i <= position; i++) {
                seed.append(seed.charAt(2 * position - i));
            }
            position++;
        }
        return seed.substring(start - 1, start - 1 + length);
    }
}
