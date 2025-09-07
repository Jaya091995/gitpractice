package javapractice;

public class primemethodwithpara 
{
		public static void disp(int no , int count)
		{
			for(int i=1;i<=5;i++)
			{
				if(no%i==0)
				{
					count++;
					
				}
				
			}
			System.out.println(no);
		}
		
		public static void main(String[] args) 
		{
			disp(5,0);
		}

}
