package com.SB.DemoApplication;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computerr {
    public void compile(){
        System.out.println("Compiling 404 error");
    }
}
