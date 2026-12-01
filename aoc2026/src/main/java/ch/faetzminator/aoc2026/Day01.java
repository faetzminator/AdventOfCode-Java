package ch.faetzminator.aoc2026;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import ch.faetzminator.aocutil.CollectionsUtil;
import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;

public class Day01 {

    public static void main(final String[] args) {
        final Day01 puzzle = new Day01();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private final Map<Integer, Integer> containers = new HashMap<>();

    public void parseLine(final String input) {
        final Integer key = Integer.parseInt(input);
        containers.put(key, Objects.requireNonNullElse(containers.get(key), 0) + 1);
    }

    public long getSolution() {
        final Map<Integer, Integer> sorted = CollectionsUtil.sortByValue(containers, true);
        final Iterator<Integer> it = sorted.keySet().iterator();
        return it.next().longValue() * it.next() * it.next();
    }
}
