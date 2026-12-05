package com.tca;

public interface Car 
{
	public void speed();
	public void milage();
	
	//Before Java 8 All implementation class required to implement abstract method But Bmw class add One New Functionality AI() they can occur PROBLEM of Abstractiom
	//Solution is Find Default Method they can have Body
	//Static Method is used For Helper they can have Body
	
	default void ai()
	{
		System.out.println("Comminf Soon.......");
	}
	
	
	public static void policy()
	{
		System.out.println("Policy!!!");
	}

}
