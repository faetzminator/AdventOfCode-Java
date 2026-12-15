package ch.faetzminator.aoc2026;

import java.util.List;

import ch.faetzminator.aocutil.CharEnum;
import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.grid.DistanceUtil;
import ch.faetzminator.aocutil.grid.ElementWithDistances;
import ch.faetzminator.aocutil.grid.Grid;
import ch.faetzminator.aocutil.grid.GridFactory;
import ch.faetzminator.aocutil.grid.Position;

public class Day10 {

    public static void main(final String[] args) {
        final Day10 puzzle = new Day10();
        final List<List<String>> lineBlocks = ScannerUtil.readNonBlankLinesBlocks();
        final Timer timer = PuzzleUtil.start();
        for (final List<String> lines : lineBlocks) {
            puzzle.parseLines(lines);
        }
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private long solution = 1L;

    private int getShortestDistance(final TileAtPosition to, final List<TileAtPosition> others) {
        int min = Integer.MAX_VALUE;
        for (final TileAtPosition from : others) {
            if (from.isReachable(to)) {
                min = Math.min(min, from.getDistance(to));
            }
        }
        return min;
    }

    public void parseLines(final List<String> input) {
        final Grid<TileAtPosition> map = new GridFactory<>(TileAtPosition.class, TileAtPosition::new).create(input);


        final List<TileAtPosition> shelters = map.stream().filter(tile -> tile.getElement() == Tile.SHELTER).toList();
        final List<TileAtPosition> robots = map.stream().filter(tile -> tile.getElement() == Tile.ROBOT).toList();

        long sum = 0L;
        for (final TileAtPosition shelter : shelters) {
            DistanceUtil.fillDistances(map, tile -> tile.getElement() != Tile.CRYSTAL, shelter);
            sum += getShortestDistance(shelter, robots);
        }
        solution*=sum;
    }

    public long getSolution() {
        return solution;
    }

    private static class TileAtPosition extends ElementWithDistances<Tile> {

        public TileAtPosition(final char character, final Position position) {
            super(Tile.byChar(character), position);
            setDistance(this, 0);
        }
    }

    private static enum Tile implements CharEnum {

        PATH('.'),
        CRYSTAL('#'),
        ROBOT('@'),
        SHELTER('S');

        private final char character;

        private Tile(final char character) {
            this.character = character;
        }

        @Override
        public char charValue() {
            return character;
        }

        public static Tile byChar(final char c) {
            return CharEnum.byChar(Tile.class, c);
        }
    }
}
