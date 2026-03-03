public class P29
{
	public static void main(String x[])
	{
		for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=10;j++)
			{
				if((j<=i || j>=11-i) && i<=5)
				{
					System.out.print("*");
				}
				else if((j<=11-i || j>=i) && i>5)
				{
					System.out.print("*");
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