package ch.faetzminator.aocutil.graph;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class NodeBase<N extends NodeBase<N, T>, T> {

    private final T key;
    private final Set<N> neighbours = new HashSet<>();

    public NodeBase(final T key) {
        this.key = key;
    }

    public T getKey() {
        return key;
    }

    public void addNeighbour(final N neighbour) {
        neighbours.add(neighbour);
    }

    public Set<N> getNeighbours() {
        return Collections.unmodifiableSet(neighbours);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key);
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj == null) || (getClass() != obj.getClass())) {
            return false;
        }
        final NodeBase<?, ?> other = (NodeBase<?, ?>) obj;
        return Objects.equals(key, other.key);
    }

    @Override
    public String toString() {
        return "Node [key=" + key + ", neighbours="
                + neighbours.stream().map(NodeBase::getKey).collect(Collectors.toList()) + "]";
    }
}
