package com.sneha.PracticeOOPS.Abstraction;


abstract class Outer {
    abstract void outerMethod();

    abstract class Inner {
        abstract void innerMethod();
    }
}

class OuterImpl extends Outer {
    void outerMethod() { System.out.println("Outer method"); }

    class InnerImpl extends Inner {
        void innerMethod() { System.out.println("Inner method"); }
    }
}

public class Test10 {
    public static void main(String[] args) {
        OuterImpl outer = new OuterImpl();
        outer.outerMethod();

        OuterImpl.InnerImpl inner = outer.new InnerImpl();
        inner.innerMethod();
    }
}
