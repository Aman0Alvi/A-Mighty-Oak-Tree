package org.example;

public class Node {
    private Squirrel data;
    private Node left;
    private Node right;

    public Node(Squirrel data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public void set_left(Node left) {
        this.left = left;
    }

    public void set_right(Node right) {
        this.right = right;
    }

    public Node left() {
        return this.left;
    }

    public Node right() {
        return this.right;
    }

    public Squirrel getData() {
        return this.data;
    }
}
