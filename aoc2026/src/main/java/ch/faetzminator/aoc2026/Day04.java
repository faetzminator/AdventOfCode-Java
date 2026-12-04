package ch.faetzminator.aoc2026;

import java.util.List;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day04 {

    public static void main(final String[] args) {
        final Day04 puzzle = new Day04();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private static final char WILDCARD = '?';

    private boolean check(final String input, final int patternLength) {
        final char[] pattern = new char[patternLength];
        System.arraycopy(input.toCharArray(), 0, pattern, 0, pattern.length);
        for (int start = pattern.length; start < input.length(); start += pattern.length) {
            for (int i = 0; i < Math.min(pattern.length, input.length() - start); i++) {
                final char current = input.charAt(start + i);
                if (pattern[i] == WILDCARD) {
                    pattern[i] = current;
                }
                if (current != pattern[i] && current != WILDCARD) {
                    return false;
                }
            }
        }
        return true;
    }

    private long solution;

    public void parseLine(final String line) {
        final String trimmed = line.replaceAll("^\\?+|\\?+$", "");
        if (trimmed.isEmpty()) {
            solution += 1;
            return;
        }
        final char first = trimmed.charAt(0);
        for (int length = 1; length < trimmed.length(); length++) {
            final char current = trimmed.charAt(length);
            if (current == first || current == WILDCARD) {
                if (check(trimmed, length)) {
                    solution += length;
                    return;
                }
            }
        }
        solution += trimmed.length();
    }

    public long getSolution() {
        return solution;
    }
}
