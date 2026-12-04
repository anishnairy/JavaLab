class Factorial
{
	public static void main(String args[])
	{
		int n=7, i, fact=1;
		for(i=1;i<=n;i++)
			fact*=i;
		System.out.println("Factorial of "+n+" is "+fact);
	}
}