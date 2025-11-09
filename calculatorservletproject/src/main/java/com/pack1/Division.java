package com.pack1;

public class Division 
{
	int c;
	public int div(int a, int b)
	{
		try
		{
			c= a / b;
			
			throw new ArithmeticException("Can't Devide a number By Zero");
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return c;
	}
}
