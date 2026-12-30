package cpen221.graphs.graph;

import java.util.List;
import java.util.Map;
import java.util.Set;

// TODO: Add class-level and method-level specifications
public interface Graph<V extends Vertex, E extends Edge<V>> {

    /* === TASK 1 === */
    boolean hasVertex(V v);
    boolean hasEdge(E e);
    boolean hasEdge(V v1, V v2);
    double edgeLength(V v1, V v2);

    /* === TASK 2 === */
    double edgeLengthSum();
    E getEdge(V v1, V v2);
    Set<V> getVertices();
    Set<E> getEdges();
    Set<E> getEdges(V v);
    Map<V, E> getNeighbours(V v);

    /* === TASK 3 === */
    double pathCost(List<V> path, PathCostType costType);
    List<V> minimumCostPath(V source, V sink, PathCostType costType);

    /* === TASK 4 === */
    double getDiameter(PathCostType costType);
    V getCenter(PathCostType costType);

    /* === TASK 5 === */
    Set<Set<V>> getComponents();
}

