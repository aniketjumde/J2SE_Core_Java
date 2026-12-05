package com.tca;

public class Employee
{
	public void test1()
	{
		Car car=new Car(){
			
			public void milage()
			{
				System.out.print("Milage!");
			}
			public void speed()
			{
				System.out.print("Speed!");
			}
		};
		
		car.milage();
		car.speed();
	}
	
}
