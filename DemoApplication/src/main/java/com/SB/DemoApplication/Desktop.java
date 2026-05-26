package com.SB.DemoApplication;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary //we use @Primary in the case of confusion because @component is on both class Desktop as well as Laptop so the SB doesn't understand who should be calling for their obj
public class Desktop implements Computerr {
    public void compile() {
        System.out.print("hello Desktop");
    }
}
