package com.spring.transactions.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServiceHelpler {

    @Transactional(propagation = Propagation.NEVER)
    public void printEmployee(){
        System.out.println("Printing Employee");
    }
}
