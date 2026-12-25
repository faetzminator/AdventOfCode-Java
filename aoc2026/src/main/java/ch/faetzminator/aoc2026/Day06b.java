package ch.faetzminator.aoc2026;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ch.faetzminator.aocutil.PuzzleUtil;
import ch.faetzminator.aocutil.ScannerUtil;
import ch.faetzminator.aocutil.Timer;
import ch.faetzminator.aocutil.graph.NodeBase;
import ch.faetzminator.aocutil.graph.NodeFactory;
import ch.faetzminator.aocutil.grid.Position;

public class Day06b {

    public static void main(final String[] args) {
        final Day06b puzzle = new Day06b();
        final List<String> lines = ScannerUtil.readNonBlankLines();
        final Timer timer = PuzzleUtil.start();
        for (final String line : lines) {
            puzzle.parseLine(line);
        }
        puzzle.addPosition("1", new Position(47, 30));
        puzzle.addPosition("2", new Position(29, 59));
        puzzle.addPosition("3", new Position(56, 35));
        final String solution = puzzle.getSolution("2026");
        PuzzleUtil.end(solution, timer);
    }

    private static final Pattern LINE_PATTERN = Pattern.compile("(\\d+)-(\\d+(,\\d+)*)");

    private final NodeFactory<NodeWithDistances, String> nodeFactory = new NodeFactory<>(NodeWithDistances::new);
    private final List<NodeWithDistances> nodesWithKnownPositions = new ArrayList<>();

    public void parseLine(final String line) {
        final Matcher matcher = LINE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("line: " + line);
        }
        nodeFactory.addNode(matcher.group(1), matcher.group(2).split(","));
    }

    public void addPosition(final String key, final Position position) {
        nodeFactory.get(key).setPosition(position);
        nodesWithKnownPositions.add(nodeFactory.get(key));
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

    private boolean works(final List<NodeWithDistances> known, final NodeWithDistances node, final int x, final int y) {
        for (final NodeWithDistances other : known) {
            final int x1 = other.getPosition().getX();
            final int y1 = other.getPosition().getY();
            final int d1 = node.getDistance(other);
            if (Math.abs(x - x1) + Math.abs(y - y1) != d1) {
                return false;
            }
        }
        return true;
    }

    private List<Position> getPossiblePositions(final List<NodeWithDistances> known, final NodeWithDistances node) {
        if (node.getPosition() != null) {
            return List.of(node.getPosition()); // already found
        }

        final List<Position> positions = new ArrayList<>();

        final int x1 = known.getFirst().getPosition().getX();
        final int y1 = known.getFirst().getPosition().getY();
        final int d1 = node.getDistance(known.getFirst());

        for (int x = x1 - d1; x <= x1 + d1; x++) {
            for (int y = y1 - d1; y <= y1 + d1; y++) {
                if (works(known, node, x, y)) {
                    positions.add(new Position(x, y));
                }
            }
        }
        return positions;
    }

    private boolean fillPositions(final List<NodeWithDistances> known, final Stack<NodeWithDistances> nodes) {
        final NodeWithDistances node = nodes.pop();
        final List<Position> positions = getPossiblePositions(known, node);
        if (nodes.isEmpty()) {
            if (positions.size() != 1) {
                nodes.add(node); // reset state
                return false;
            }
            node.setPosition(positions.getFirst());
            return true;
        }
        known.add(node);
        for (final Position position : positions) {
            node.setPosition(position);
            if (fillPositions(known, nodes)) {
                return true;
            }
        }
        // reset state (cleaner to simply copy collections?)
        node.setPosition(null);
        nodes.add(node);
        known.removeLast();
        return false;
    }

    public String getSolution(final String id) {
        final Collection<NodeWithDistances> nodes = nodeFactory.build();

        for (final NodeWithDistances node : nodesWithKnownPositions) {
            // store distances to known positions to all nodes
            calculateDistance(nodes, node);
        }
        final Stack<NodeWithDistances> nodesToPopulate = new Stack<>();
        for (final NodeWithDistances node : nodes) {
            // checking corners and the target element should be enough
            if (node.getNeighbours().size() == 2 || node.getKey().equals(id)) {
                // again, store distances in advance
                calculateDistance(nodes, node);
                nodesToPopulate.add(node);
            }
        }
        fillPositions(new ArrayList<>(nodesWithKnownPositions), nodesToPopulate);
        final Position position = nodeFactory.get(id).getPosition();
        if (position != null) {
            return String.valueOf(position.getX()) + "," + position.getY();
        }
        throw new IllegalArgumentException();
    }

    private static class NodeWithDistances extends NodeBase<NodeWithDistances, String> {

        private final Map<NodeWithDistances, Integer> distances = new HashMap<>();
        private Position position;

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

        public void setPosition(final Position position) {
            this.position = position;
        }

        public Position getPosition() {
            return position;
        }
    }
}
