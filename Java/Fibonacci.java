class Fibonacci
{
	public static void main(String args[])
	{
		int n=10, sum=1, prev=0, i;
		System.out.println("Fibonacci Sequence:");
		System.out.println(prev);
		System.out.println(sum);
		for(i=2;i<n;i++)
		{
			sum+=prev;
			System.out.println(sum);
			prev=sum-prev;
		}
	}
}