package javapractice;

public class Primenumber 
{

	public static void main(String[] args) 
	{
		int no=9;
		int count = 0;
		for(int i=1;i<=9;i++)
		{
			if (no%i==0)
			{
				count++;
				
			}
			
		}
		if(count==2)
		{
			System.out.println(no+" "+"is a prime no");
		}
		else
		{
			System.out.println(no+" "+"is not a prime no");
		}
	}
	
		

}
