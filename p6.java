import java.util.Scanner;
public class p6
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

	static void Delete()
	{
		if(front==-1 || front>rear)
			{
			System.out.println("Queue is Underflow. Element can not be deleted");
			}
		else
			{
			System.out.println(que[front] + "Element is deleted");
			front ++;
			}		
	}
	static void Search(int value)
	{
		if(front==-1 || front>rear)
			{
			System.out.println("Queue is Empty. Element can not be Searched");
			}
		else
			{
				boolean found=false;
				for(int i=front;i<=rear;i++)
				{
					if(que[i]==value)
							found=true;
				}
				if(found)
					System.out.println(value + " is found in Queue.");
				else
					System.out.println(value + " is NOT found in Queue.");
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
			System.out.println("2. Dequeue (Delete)");
			System.out.println("3. Search");
			System.out.println("4. Display");
			System.out.println("5. Exit");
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
					Delete();
					break;
				case 3:
					System.out.print("Enter the value for Search operation: ");
					value=sc.nextInt();
					Search(value);
					break;
				case 4:
					Display();
					break;
				case 5:
					System.exit(0);
				default:
					System.out.println("Invalid choice.....");
			}

	}while(ch!=5);
	}
}