package com.sneha.PracticeOOPS.Abstraction;

abstract class Base{


    Base(String msg){
        System.out.println(msg + ": From base");
    }
    static void hello(){//static method in abstract class
        System.out.println("Call me : hello");
    }
    abstract void printMsg();
}

class Derived extends Base{

    Derived(String msg){
        super(msg); // call base contructor
        System.out.println(msg + ": From Derived");
    }
    @Override
    void printMsg(){
        System.out.println("I am living with ITP");
    }
}
abstract class AbstractConstructor { // abstraction with main
    public static void main(String[] args) {
        Base a = new Derived("Call me Hematologist");
        a.printMsg();
        Base.hello();
    }
}
