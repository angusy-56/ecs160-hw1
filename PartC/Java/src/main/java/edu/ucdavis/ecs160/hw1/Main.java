package edu.ucdavis.ecs160.hw1;

public class Main {
    public static void main(String[] args) {
        Evaluator ev = new Evaluator();

        int r = ev.evaluate(new Num(42));
        System.out.println("Test 1 = " + r);
        assert r == 42;

        r = ev.evaluate(new Add(new Num(1), new Num(2)));
        System.out.println("Test 2 = " + r);
        assert r == 3;

        r = ev.evaluate(new Sub(new Num(10), new Num(4)));
        System.out.println("Test 3 = " + r);
        assert r == 6;

        r = ev.evaluate(new Mult(new Num(6), new Num(7)));
        System.out.println("Test 4 = " + r);
        assert r == 42;

        r = ev.evaluate(new Div(new Num(20), new Num(5)));
        System.out.println("Test 5 = " + r);
        assert r == 4;

        // 10 + 2*3 = 16
        Expr e = new Add(new Num(10), new Mult(new Num(2), new Num(3)));
        r = ev.evaluate(e);
        System.out.println("Test 6 = " + r);
        assert r == 16;

        r = ev.evaluate(new Sub(new Sub(new Num(10), new Num(3)), new Num(2)));
        System.out.println("Test 7 = " + r);
        assert r == 5;

        r = ev.evaluate(new Div(new Num(7), new Num(2)));
        System.out.println("Test 8 = " + r);
        assert r == 3; // integer division

        System.out.println("All assertions passed");
    }
}
