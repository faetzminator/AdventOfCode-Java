package ch.faetzminator.aoc2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import ch.faetzminator.aocutil.CharEnum;
import ch.faetzminator.aocutil.Direction;
import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.grid.ElementAtPosition;
import ch.faetzminator.aocutil.grid.Grid;
import ch.faetzminator.aocutil.grid.GridFactory;
import ch.faetzminator.aocutil.grid.Position;

public class Day09 {

    public static void main(final String[] args) {
        final Day09 puzzle = new Day09();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        puzzle.parseLines(lines);
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private Grid<TileAtPosition> mainboard;

    public void parseLines(final List<String> input) {
        mainboard = new GridFactory<>(TileAtPosition.class, TileAtPosition::new).create(input);
    }

    public long getSolution() {
        final Queue<TileAtPosition> queue = new LinkedList<>(
                mainboard.stream().filter(el -> el.getElement() == Tile.DAMAGED).toList());
        while (!queue.isEmpty()) {
            final TileAtPosition tile = queue.poll();
            if (tile.getElement() != Tile.DAMAGED) {
                continue; // oops
            }
            final Set<Direction> working = new HashSet<>();
            for (final Direction lookingAt : Direction.values()) {
                final TileAtPosition other = mainboard.getAt(tile.getPosition().move(lookingAt));
                if (other != null && other.getElement().getDirections().contains(lookingAt.getOpposite())) {
                    working.add(lookingAt);
                }
            }
            if (working.size() > 2) {
                final Set<Direction> remove = new HashSet<>();
                for (final Direction lookingAt : working) {
                    if (mainboard.getAt(tile.getPosition().move(lookingAt)).getElement() == Tile.DAMAGED) {
                        remove.add(lookingAt);
                    }
                }
                working.removeAll(remove);
            }
            if (working.size() == 2) {
                mainboard.setAt(tile.getPosition(), new TileAtPosition(Tile.byDirections(working), tile.getPosition()));
                for (final Direction lookingAt : Direction.values()) {
                    final TileAtPosition other = mainboard.getAt(tile.getPosition().move(lookingAt));
                    if (other != null) {
                        queue.add(other);
                    }
                }
            }
        }

        long solution = 0L;
        for (final TileAtPosition tile : mainboard) {
            solution += tile.getElement().getPrintTime()
                    * (1 + tile.getPosition().getX() * 1000L + tile.getPosition().getY());
        }
        return solution;
    }

    private static class TileAtPosition extends ElementAtPosition<Tile> {

        public TileAtPosition(final char character, final Position position) {
            this(Tile.byChar(character), position);
        }

        public TileAtPosition(final Tile element, final Position position) {
            super(element, position);
        }
    }

    private static enum Tile implements CharEnum {

        OBSTRUCTION('#', 0),
        DAMAGED('.', 0, Direction.values()),
        VERTICAL('|', 2, Direction.NORTH, Direction.SOUTH),
        HORIZONTAL('-', 3, Direction.EAST, Direction.WEST),
        BEND1('F', 5, Direction.SOUTH, Direction.EAST),
        BEND2('7', 7, Direction.SOUTH, Direction.WEST),
        BEND3('L', 11, Direction.NORTH, Direction.EAST),
        BEND4('J', 13, Direction.NORTH, Direction.WEST);

        private final char character;
        private final int printTime;
        private final Set<Direction> directions;

        private Tile(final char character, final int printTime, final Direction... directions) {
            this.character = character;
            this.printTime = printTime;
            this.directions = new LinkedHashSet<>(Arrays.asList(directions));
        }

        @Override
        public char charValue() {
            return character;
        }

        public int getPrintTime() {
            return printTime;
        }

        public Set<Direction> getDirections() {
            return directions;
        }

        public static Tile byChar(final char c) {
            return CharEnum.byChar(Tile.class, c);
        }

        public static Tile byDirections(final Set<Direction> directions) {
            for (final Tile tile : values()) {
                if (tile.getDirections().equals(directions)) {
                    return tile;
                }
            }
            return null;
        }
    }
}
