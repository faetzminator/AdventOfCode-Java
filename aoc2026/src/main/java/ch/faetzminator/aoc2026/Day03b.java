package ch.faetzminator.aoc2026;

import java.util.List;

import ch.faetzminator.aocutil.CharEnum;
import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.grid.Grid;
import ch.faetzminator.aocutil.grid.GridFactory;

public class Day03b {

    public static void main(final String[] args) {
        final Day03b puzzle = new Day03b();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        puzzle.parseLines(lines);
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private Grid<Point> grid;

    public void parseLines(final List<String> input) {
        grid = new GridFactory<>(Point.class, (character, position) -> Point.byChar(character)).create(input);
    }

    private boolean ok(final int x, final int y, final int x2, final int y2) {
        final int xDist = x2 - x;
        final int yDist = y2 - y;
        if (x - yDist < 0 || y2 + xDist >= grid.getYSize()) {
            // TODO move logic into countSquares loops
            return false;
        }
        return grid.getAt(x2, y2).isTree() && grid.getAt(x - yDist, y + xDist).isTree()
                && grid.getAt(x2 - yDist, y2 + xDist).isTree();
    }

    private long countSquares(final int x, final int y) {
        long sum = 0L;
        if (grid.getAt(x, y).isTree()) {
            for (int x2 = x + 1; x2 < grid.getXSize(); x2++) {
                for (int y2 = y; y2 < grid.getYSize(); y2++) {
                    if (ok(x, y, x2, y2)) {
                        sum++;
                    }
                }
            }
        }
        return sum;
    }

    public long getSolution() {
        long sum = 0L;
        for (int x = 0; x < grid.getXSize(); x++) {
            for (int y = 0; y < grid.getYSize(); y++) {
                sum += countSquares(x, y);
            }
        }
        return sum;
    }

    public static enum Point implements CharEnum {
        TREE('#'),
        GROUND('.');

        private final char character;

        private Point(final char character) {
            this.character = character;
        }

        @Override
        public char charValue() {
            return character;
        }

        public static Point byChar(final char c) {
            return CharEnum.byChar(Point.class, c);
        }

        public boolean isTree() {
            return this == TREE;
        }
    }
}
