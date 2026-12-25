package ch.faetzminator.aocutil.grid;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import ch.faetzminator.aocutil.CharPrintable;

public class ElementWithDistances<T extends CharPrintable> extends ElementAtPosition<T> {

    private final Map<ElementWithDistances<T>, Integer> distances = new HashMap<>();

    public ElementWithDistances(final T element, final Position position) {
        super(element, position);
        setDistance(this, 0);
    }

    public Map<ElementWithDistances<T>, Integer> getDistances() {
        return Collections.unmodifiableMap(distances);
    }

    public boolean setDistance(final ElementWithDistances<T> to, final int distance) {
        return distances.putIfAbsent(to, distance) == null;
    }

    public boolean isReachable(final ElementAtPosition<T> to) {
        return distances.containsKey(to);
    }

    public int getDistance(final ElementAtPosition<T> to) {
        return distances.get(to);
    }
}
