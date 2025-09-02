import java.util.Scanner;
public class erray
{
	public static void main(String arg[])
	{
		int rows,cols,i,j;
		 Scanner sc=new Scanner(System.in);
		rows=sc.nextInt();
		System.out.println("Enter the value of rows");
		cols=sc.nextInt();

	int a[][]=new int[rows][cols];
	// to take value from users
		for(i=0;i<rows;i++) //for taking row index
		{
			for(j=0;j<cols;j++) //for taking column index
			{
				System.out.println("a["+i+"]["+j+"]-");
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println(" === Row Major Element ===");
		for(i=0;i<rows;i++);
		{
			for(j=0;j<cols;j++) 
			{
				System.out.println(a[i][j]+"");
			}	
		}
		System.out.println();
		System.out.println("=== Column Major Element ===");
		for(j=0;j<cols;j++)
		{ 
			for(i=0;i<rows;i++)
			{
				System.out.print(a[i][j]+"");
			}
		}
	}
}