package javapractice;

 class Area
{     
	 static double disp(int r)
	 {
	 
	 double res=3.14*r*r;
	 return res;
	 }
}
 class Nonarea
 {

	public static void main(String[] args)
	{
		double x = Area.disp(10);
		System.out.println(x);

	}

}
 