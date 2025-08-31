package com.sneha.PracticeOOPS.Abstraction;

abstract class Animal {
    abstract void sound(); // abstract method
    public void haveTail(){ // concreate methods
        System.out.println("All Animals must have a tail");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Bhao Bhao");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Meow Meow");
    }
}

public class Main{
    public static void main(String[] args) {
        Animal d = new Dog(); //upcasting
        Animal c= new Cat();
        d.sound();
        c.sound();
        d.haveTail();

    }
}
