package com.SB.DemoApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Dev {
    @Autowired// ->Field Injection
    @Qualifier("laptop")//it is used when the both the class having @primary as well then to differentiate we use @qualifier to prioritise
    private Computerr comp;
//    private Laptop laptop;

//    public Dev(Laptop laptop){     ->Constructor Injection(do not need @Autowired because its default )
//        this.laptop=laptop;
//    }

//    @Autowired
//    public void setLaptop(Laptop laptop){
//      this.laptop=laptop;   //-> Setter Injection (in setter inj and field inj we need @autowired to specify it )
//    }
    public void build(){
        comp.compile();
        System.out.println("working so hard");
    }
}
