import java.util.Scanner;
public class p5
{
	static int MAX=5;
	static int front=-1;
	static int rear=-1;
	static int que[]=new int[MAX];
	static void Insert(int value)
	{
		if(rear==MAX-1)
		{
			System.out.println("Queue is overflow. Element can not be inserted");
		}
		else{
				if(front==-1)
						front=0;
				rear++;
				que[rear]=value;

			}
	}
	static void Display()
	{
		if(front==-1 || front>rear)
			{
			System.out.println("Queue is Empty. Element can not be Displayed");
			}
		else{
			System.out.println("Queue elements..");
			for(int i=front;i<=rear;i++)
				System.out.println(que[i]);
			}
	}
	public static void  main(String arg[])	
	{
		Scanner sc=new Scanner(System.in);
		int ch,value;
		do{
			System.out.println("===Queue===");
			System.out.println("1. Enqueue (Insert)");
			System.out.println("2. Display");
			System.out.println("3. Exit");
			System.out.println("Enter your choice:");
			ch=sc.nextInt();
			switch(ch)
			{
				case 1:
					System.out.println("Enter the value for enqueue operation: ");
					value=sc.nextInt();
					Insert(value);
					break;
				case 2:
					Display();
					break;
				case 3:
					System.exit(0);
				default:
					System.out.println("Invalid choice.....");
			}

	}while(ch!=3);
	}
}