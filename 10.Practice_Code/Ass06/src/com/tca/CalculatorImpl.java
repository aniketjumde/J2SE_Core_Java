package com.tca;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator  
{

	protected CalculatorImpl() throws RemoteException {
		super();
	}

	@Override
	public int findExpo(int a, int b) {

		int result=1;	
		for(int i=0;i<b;i++)
		{
			result+=a*b;
		}
		return result;
	}

}
