package com.sneha.PracticeOOPS.Abstraction;

interface Sneha{
   void face();
   // Java automatically assumes here public abstact in Interface so when declaring in classes it must be public
}

abstract class Girl implements Sneha{
    // left face() unimplemented, so class stays abstract
}

class CuteGirl extends Girl{
    @Override
    public void face(){
        System.out.println("Sneha is cute");
    }
}

public class InterfaceAbstraction {
    public static void main(String[] args) {
        Sneha girl= new CuteGirl();
        // Interface -> child class extended base
        girl.face();
    }
}
