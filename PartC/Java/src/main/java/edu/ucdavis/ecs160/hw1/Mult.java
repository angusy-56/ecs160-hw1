package edu.ucdavis.ecs160.hw1;

public class Mult implements Expr {
    private Expr left;
    private Expr right;

    public Mult(Expr left, Expr right) {
        this.left = left;
        this.right = right;
    }

    public Expr getLeft() {
        return left;
    }

    public Expr getRight() {
        return right;
    }

    public <R> R accept(ExprVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
