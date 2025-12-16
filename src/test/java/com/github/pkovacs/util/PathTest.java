package com.github.pkovacs.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PathTest {

    @Test
    void test() {
        // Construct paths: A->B->D->E and A->C->D->E
        var p0 = new Path<>("A", 0, null);
        var p1a = new Path<>("B", 1, p0);
        var p2a = new Path<>("D", 2, p1a);
        var p3a = new Path<>("E", 3, p2a);
        var p1b = new Path<>("C", 1, p0);
        var p2b = new Path<>("D", 2, p1b);
        var p3b = new Path<>("E", 3, p2b);

        // Test equals(): all nodes should be checked along the path, but distances should not
        assertEquals(new Path<>("A", 0, null), p0);
        assertEquals(new Path<>("B", 1, new Path<>("A", -1, null)), p1a);
        assertEquals(new Path<>("D", 2, new Path<>("B", 0, new Path<>("A", 42, null))), p2a);
        assertNotEquals(new Path<>("D", 2, p1b), p2a);
        assertNotEquals(p3a, p3b);

        // Test hashCode(): all nodes should be checked along the path, but distances should not
        assertEquals(new Path<>("A", 0, null).hashCode(), p0.hashCode());
        assertEquals(new Path<>("B", 1, new Path<>("A", -1, null)).hashCode(), p1a.hashCode());
        assertEquals(new Path<>("D", 2, new Path<>("B", 0, new Path<>("A", 42, null))).hashCode(), p2a.hashCode());
        assertNotEquals(p3a.hashCode(), p3b.hashCode());

        // Test toString()
        assertEquals("Path to E, dist=3, nodes=[A, B, D, E]", p3a.toString());
        assertEquals("Path to E, dist=3, nodes=[A, C, D, E]", p3b.toString());
        assertEquals("Path to D, dist=2, nodes=[A, B, D]", p2a.toString());
        assertEquals("Path to B, dist=1, nodes=[A, B]", p1a.toString());
        assertEquals("Path to A, dist=0, nodes=[A]", p0.toString());
    }

}
