package ch.faetzminator.aoc2026;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.graph.NodeBase;
import ch.faetzminator.aocutil.graph.NodeFactory;

public class Day06 {

    public static void main(final String[] args) {
        final Day06 puzzle = new Day06();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        final long solution = puzzle.getSolution();
        PuzzleUtil.end(solution, timer);
    }

    private static final Pattern LINE_PATTERN = Pattern.compile("(\\d+)-(\\d+(,\\d+)*)");

    private final NodeFactory<NodeWithDistances, String> nodeFactory = new NodeFactory<>(NodeWithDistances::new);

    public void parseLine(final String line) {
        final Matcher matcher = LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " + line);
        }
        nodeFactory.addNode(matcher.group(1), matcher.group(2).split(","));
    }

    private void calculateDistance(final Collection<NodeWithDistances> nodes, final NodeWithDistances from) {
        final Queue<NodeWithDistances> queue = new LinkedList<>();
        queue.add(from);
        while (!queue.isEmpty()) {
            final NodeWithDistances node = queue.poll();
            final int distance = node.getDistance(from) + 1;
            for (final NodeWithDistances next : node.getNeighbours()) {
                if (next.setDistance(from, distance)) {
                    queue.add(next);
                }
            }
        }
    }

    public boolean isMiddle(final NodeWithDistances nodeToCheck, final Collection<NodeWithDistances> corners) {
        final Iterator<NodeWithDistances> it = corners.iterator();
        if (it.hasNext()) {
            final Integer distance = nodeToCheck.getDistance(it.next());
            while (it.hasNext()) {
                if (!distance.equals(nodeToCheck.getDistance(it.next()))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public long getSolution() {
        final Collection<NodeWithDistances> nodes = nodeFactory.build();

        final List<NodeWithDistances> corners = new ArrayList<>(4);
        for (final NodeWithDistances node : nodes) {
            if (node.getNeighbours().size() == 2) {
                corners.add(node);
            }
        }

        for (final NodeWithDistances corner : corners) {
            calculateDistance(nodes, corner);
        }

        for (final NodeWithDistances node : nodes) {
            if (isMiddle(node, corners)) {
                return Long.parseLong(node.getKey());
            }
        }
        throw new IllegalArgumentException("no solution");
    }

    private static class NodeWithDistances extends NodeBase<NodeWithDistances, String> {

        private final Map<NodeWithDistances, Integer> distances = new HashMap<>();

        public NodeWithDistances(final String key) {
            super(key);
            distances.put(this, 0);
        }

        public boolean setDistance(final NodeWithDistances to, final int distance) {
            return distances.putIfAbsent(to, distance) == null;
        }

        public int getDistance(final NodeWithDistances to) {
            return distances.get(to);
        }
    }
}
