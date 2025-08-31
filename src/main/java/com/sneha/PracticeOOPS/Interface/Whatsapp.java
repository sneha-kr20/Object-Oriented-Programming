package com.sneha.PracticeOOPS.Interface;

import java.net.SocketOption;

public class Whatsapp implements Apps{
    @Override
    public void whatsapp() {
        System.out.println("I am running whatsapp");
    }
    @Override
    public void run(){
        System.out.println("Start running Whatsapp");

    }
    @Override
    public void stop(){
        System.out.println("Stop now");

    }
}
