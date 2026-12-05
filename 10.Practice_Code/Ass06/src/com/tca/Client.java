package com.tca;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class Client {

	public static void main(String args[]) throws MalformedURLException, RemoteException, NotBoundException
	{
		Calculator obj =(Calculator) Naming.lookup("Calculator");

	        int result = obj.findExpo(10, 20);

	        System.out.println("Result = " + result);
	}
}
