package javapractice;

public class Factorial 
{
     public static int disp()
     {
    	 int no=4;
 		int fact=1;
 		for(int i=1;i<=4;i++)
 		{
 			fact=fact*i;
 		}
 		return fact;
     }
	public static void main(String[] args) 
	{
		
		int x=disp();
		System.out.println(x);
		
	}

}
