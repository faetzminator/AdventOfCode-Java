package ch.faetzminator.aoc2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.grid.Position;

public class Day07 {

    public static void main(final String[] args) {
        final Day07 puzzle = new Day07();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final String solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private static final Pattern AT_LINE_PATTERN = Pattern.compile("([A-Z]+) is at (\\d+),(\\d+)");
    private static final Pattern FROM_LINE_PATTERN = Pattern.compile("([A-Z]+) is ([+-]\\d+),([+-]\\d+) from ([A-Z]+)");
    private static final Pattern BETWEEN_LINE_PATTERN = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");

    private static final String MISSING_LOCATION = "SHOVEL";

    private final Map<String, Positionable> instructions = new HashMap<>();

    public void parseLine(final String line) {
        Matcher matcher = AT_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            final String id = matcher.group(1);
            final int x = Integer.parseInt(matcher.group(2));
            final int y = Integer.parseInt(matcher.group(3));
            instructions.put(id, new At(new Position(x, y)));
            return;
        }
        matcher = FROM_LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            final String id = matcher.group(1);
            final String other = matcher.group(4);
            final int x = Integer.parseInt(matcher.group(2));
            final int y = Integer.parseInt(matcher.group(3));
            instructions.put(id, new RelativeTo(instructions, new Position(x, y), other));
            return;
        }
        matcher = BETWEEN_LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " +line);
        }
        final String id = matcher.group(1);
        final String other1 = matcher.group(2);
        final String other2 = matcher.group(3);
        instructions.put(id, new Between(instructions, other1, other2));
    }

    public String getSolution() {
        final Position position = instructions.get(MISSING_LOCATION).getPosition();
        return String.valueOf(position.getX()) + "," + position.getY();
    }

    private static interface Positionable {

        Position getPosition();
    }

    private static class At implements Positionable {

        private final Position position;

        public At(final Position position) {
            this.position = position;
        }

        @Override
        public Position getPosition() {
            return position;
        }
    }

    private static class RelativeTo implements Positionable {

        private final Map<String, Positionable> instructions;
        private final Position relative;
        private final String to;
        private Position position;

        public RelativeTo(final Map<String, Positionable> instructions, final Position relative, final String to) {
            this.instructions = instructions;
            this.relative = relative;
            this.to = to;
        }

        @Override
        public Position getPosition() {
            if (position == null) {
                final Position other = instructions.get(to).getPosition();
                position = new Position(other.getX() + relative.getX(), other.getY() + relative.getY());
            }
            return position;
        }
    }

    private static class Between implements Positionable {

        private final Map<String, Positionable> instructions;
        private final String a;
        private final String b;
        private Position position;

        public Between(final Map<String, Positionable> instructions, final String a, final String b) {
            this.instructions = instructions;
            this.a = a;
            this.b = b;
        }

        @Override
        public Position getPosition() {
            if (position == null) {
                final Position ap = instructions.get(a).getPosition();
                final Position bp = instructions.get(b).getPosition();
                position = new Position((ap.getX() + bp.getX()) / 2, (ap.getY() + bp.getY()) / 2);
            }
            return position;
        }
    }
}
