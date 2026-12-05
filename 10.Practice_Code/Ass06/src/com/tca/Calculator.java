package com.tca;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {

	public int findExpo(int a,int b) throws RemoteException;
}
