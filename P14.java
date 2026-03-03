public class P14
{
	public static void main(String x[])
	{
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i==1)
				{
					System.out.print(j);
				}
				else if(j==1)
				{
					System.out.print(i);
				}
				else if(i+j==6)
				{
					System.out.print("5");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}