package com.tca;

import java.rmi.Naming;

public class Server {
    public static void main(String[] args) throws Exception {

        CalculatorImpl obj = new CalculatorImpl();

        Naming.rebind(
            "rmi://127.0.0.1:1099/Calculator",
            obj
        );

        System.out.println("RMI Server Started...");
    }
}