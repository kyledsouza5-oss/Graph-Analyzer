package cpen221.graphs.graph;

import java.util.NoSuchElementException;

/**
 * Parametrized, immutable implementation of a graph edge.
 *
 * <p>Implements some basic operations for graph edges,
 * such as obtaining the vertices that are end-points
 * of the edge, the length of the edge, and to determine
 * if an edge is incident on a vertex or if two edges
 * intersect.</p>
 *
 * <p>In this implementation, the first vertex of an edge,
 * returned by {@code v1()} is the vertex with smaller
 * identifier relative to the vertex returned by {@code v2()}.</p>
 *
 * @param <V> the vertex type
 *
 * @author CPEN 221 Staff
 */
public class Edge<V extends Vertex> {
    /*
        Representation Invariant:
            v1.id() < v2.id()
     */

    private V v1;
    private V v2;
    private double length;

    public Edge(V v1, V v2) {
        this(v1, v2, 1);
    }

    public Edge(V v1, V v2, double length) {
        if (v1 == null || v2 == null) {
            throw new IllegalArgumentException("Vertices cannot be null");
        }
        if (v1.equals(v2)) {
            throw new IllegalArgumentException("The same vertex cannot be at both ends of an edge");
        }
        if (length < 0) {
            throw new IllegalArgumentException("Edge weight cannot be negative");
        }

        if (v1.id() < v2.id()) {
            this.v1 = v1;
            this.v2 = v2;
        }
        else {
            this.v1 = v2;
            this.v2 = v1;
        }

        this.length = length;
    }

    public V v1() {
        return v1;
    }

    public V v2() {
        return v2;
    }

    public double length() {
        return length;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Edge<?> other) {
            if (other.v1.equals(this.v1) && other.v2.equals(this.v2)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        return v1.hashCode() + v2.hashCode();
    }

    public boolean incident(V v) {
        if (v == null) {
            return false;
        }
        return(v.equals(v1) || v.equals(v2));
    }

    public boolean intersects(Edge<V> e) {
        if (e == null) {
            return false;
        }
        return this.incident(e.v1) || this.incident(e.v2);
    }

    public V intersection(Edge<V> e) throws NoSuchElementException {
        if (e == null) {
            throw new NoSuchElementException("No common vertex");
        }
        if (this.v1.equals(e.v1) || this.v1.equals(e.v2)) {
            return this.v1;
        }
        if (this.v2.equals(e.v1) || this.v2.equals(e.v2)) {
            return this.v2;
        }
        throw new NoSuchElementException("No common vertex");
    }

    public V distinctVertex(V v) {
        if (this.v1.equals(v)) {
            return this.v2;
        } else {
            return this.v1;
        }
    }

    public V distinctVertex(Edge<V> e) {
        if (this.equals(e)) {
            throw new NoSuchElementException("No distinct vertex");
        }
        V sv;
        try {
            sv = this.intersection(e);
        }
        catch (NoSuchElementException nse) {
            // when there is no common vertex,
            // return any vertex (deterministic choice of v1 is okay).
            return v1;
        }
        if (v1.equals(sv)) {
            return v2;
        } else {
            return v1;
        }
    }
}
