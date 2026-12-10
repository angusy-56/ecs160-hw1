package edu.ucdavis.ecs160.hw1;

public class Evaluator implements ExprVisitor<Integer> {

    public int evaluate(Expr e) {
        return e.accept(this);
    }

    public Integer visit(Num n) {
        return n.getValue();
    }

    public Integer visit(Add e) {
        return evaluate(e.getLeft()) + evaluate(e.getRight());
    }

    public Integer visit(Sub e) {
        return evaluate(e.getLeft()) - evaluate(e.getRight());
    }

    public Integer visit(Mult e) {
        return evaluate(e.getLeft()) * evaluate(e.getRight());
    }

    public Integer visit(Div e) {
        return evaluate(e.getLeft()) / evaluate(e.getRight());
    }
}
