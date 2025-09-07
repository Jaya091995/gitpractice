package javapractice;

 class Sample
{
    static void disp() 
    {
        int a = 10;
        System.out.println(a);
    }
}

 class Mainnonstatic
 {
    public static void main(String[] args) 
    {
        Sample.disp();
    }

}
