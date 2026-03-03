public class P28
{
	public static void main(String x[])
	{
		for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=10;j++)
			{
				if(((j>=1 && j<=6-i) || (j>=i+5 && j<=10)) && i<=5)
				{
					System.out.print("*");
				}
				else if(((j>=1 && j<=i-5) || (j>=16-i && j<=10)) && i>5)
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