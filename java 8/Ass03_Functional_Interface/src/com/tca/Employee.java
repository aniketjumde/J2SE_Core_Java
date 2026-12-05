package com.tca;

public class Employee 
{
	public void test()
	{
		//Using Anonymus Class
		Car car1=new Car() {
			
			@Override
			public void speed()
			{
				System.out.println("Speed Running..!");
			}
		};
		
		car1.speed();
		
		//Using  Lambda Expression
		
		Car car2=()->System.out.println("Speed Running..!");
		car2.speed();
	}

}
