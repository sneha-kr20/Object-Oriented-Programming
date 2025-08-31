package com.sneha.PracticeOOPS.Abstraction;

abstract class Shape{
    abstract void fillShape();
    void info(){
        System.out.println("Must have a shape");
    }
}

abstract class Circle extends Shape{
   abstract void area();
}

class Area extends Circle{
    @Override
    void area(){
        System.out.println("Circle area is 3.14*r*r");
    }
    @Override
    void fillShape(){
        System.out.println("Cirlce is red color");
    }
}
public class MultiAbstraction {
    public static void main(String[] args) {
        Circle c = new Area(); // upcasting
        c.area();
        c.fillShape();
        c.info();
        //shape->circle->area (circle has all methods) //upcating
    }
}
