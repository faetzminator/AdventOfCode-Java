package ch.faetzminator.aocutil.graph;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class NodeFactory<N extends NodeBase<N, T>, T> {

    private final NodeFactory_<N, T> nodeFactory;
    private final Map<T, N> nodes = new HashMap<>();
    private final boolean directed;

    public NodeFactory() {
        this(false);
    }

    @SuppressWarnings("unchecked")
    public NodeFactory(final boolean directed) {
        this(key -> (N) new Node<T>(key), directed);
    }

    public NodeFactory(final NodeFactory_<N, T> nodeFactory) {
        this(nodeFactory, false);
    }

    public NodeFactory(final NodeFactory_<N, T> nodeFactory, final boolean directed) {
        this.nodeFactory = nodeFactory;
        this.directed = directed;
    }

    @SuppressWarnings("unchecked")
    public void addNode(final T key, final T... neighbourKeys) {
        final N node = getOrCreateNode(key);
        for (final T neighbourKey : neighbourKeys) {
            final N neighbourNode = getOrCreateNode(neighbourKey);
            node.addNeighbour(neighbourNode);
            if (!directed) {
                neighbourNode.addNeighbour(node);
            }
        }
    }

    private N getOrCreateNode(final T key) {
        if (!nodes.containsKey(key)) {
            nodes.put(key, nodeFactory.create(key));
        }
        return nodes.get(key);
    }

    public N get(final T key) {
        if (!nodes.containsKey(key)) {
            throw new NullPointerException();
        }
        return nodes.get(key);
    }

    public Collection<N> build() {
        return nodes.values();
    }

    public static interface NodeFactory_<N extends NodeBase<N, T>, T> {
        public N create(final T key);
    }
}
