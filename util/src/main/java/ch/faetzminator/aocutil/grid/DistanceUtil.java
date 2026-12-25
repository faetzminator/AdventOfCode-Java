package ch.faetzminator.aocutil.grid;

import java.util.LinkedList;
import java.util.Queue;
import java.util.function.Function;

import ch.faetzminator.aocutil.CharPrintable;
import ch.faetzminator.aocutil.Direction;

public final class DistanceUtil {

    private DistanceUtil() {
    }

    public static <E extends ElementWithDistances<T>, T extends CharPrintable> void fillDistances(final Grid<E> grid,
            final Function<E, Boolean> possible, final E from) {

        final Queue<E> queue = new LinkedList<>();
        queue.add(from);
        while (!queue.isEmpty()) {
            final E current = queue.poll();
            final int distance = current.getDistance(from) + 1;
            for (final Direction direction : Direction.values()) {
                final E next = grid.getAt(current.getPosition().move(direction));
                if (next != null && possible.apply(next) && next.setDistance(from, distance)) {
                    queue.add(next);
                }
            }
        }
    }
}
