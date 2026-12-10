package edu.ucdavis.ecs160.hw1;

public class Div implements Expr {
    private Expr left;
    private Expr right;

    public Div(Expr left, Expr right) {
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
