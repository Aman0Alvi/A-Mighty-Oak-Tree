package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void nodeStoresChildrenCorrectly() {
        Squirrel cheeks = new Squirrel("Cheeks");
        Squirrel squeaks = new Squirrel("Squeaks");
        Squirrel fluffybutt = new Squirrel("Mr. Fluffy Butt");

        Node root = new Node(cheeks);
        Node left = new Node(squeaks);
        Node right = new Node(fluffybutt);

        root.set_left(left);
        root.set_right(right);

        assertEquals("Squeaks", root.left().getData().getName());
        assertEquals("Mr. Fluffy Butt", root.right().getData().getName());
    }
}
