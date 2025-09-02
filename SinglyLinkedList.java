import java.util.Scanner;
class Node
{
	int data;
	Node next;
	Node(int value)
	{
		data=value;
		next=null;
	}
}
public class SinglyLinkedList
{
	static Node head=null;
	static void InsertAtBegin(int value)
	{
		Node newNode=new Node(value);
		newNode.next=head;
		head=newNode;
		 System.out.println(newNode.data + " Inserted at Beginning");
	}
	static void InsertAtEnd(int value)
	{
		Node newNode=new Node(value);
		if(head==null)
		{
			head=newNode;
		}
		else
		{
			Node temp=head;
			while(temp.next!=null)
			{
				temp=temp.next;
			}
			temp.next=newNode;
			System.out.println(newNode.data + " Inserted at End.");
		}
	}
	static void display()
	{
		if(head==null)
		{
			System.out.println("Linked List is Empty");
			return;
		}
		else
		{
			Node temp=head;
			System.out.println("Linked List Element....");
			while(temp.next!=null)
			{
				System.out.print(temp.data + "->");
				temp=temp.next;
			}
			System.out.print("NULL");
		}	
		System.out.println();
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int ch,value;
		do
		{
			System.out.println("===Singly Linked List===");
			System.out.println("1. Insert at Beginning");
			System.out.println("2. Insert at End");
			System.out.println("3. Display");			
			System.out.println("4. Exit");
			System.out.println("Enter your choice");
			ch=sc.nextInt();
			switch(ch)
			{
				case 1:	
						System.out.println("Enter value at beginning:");
						value=sc.nextInt();
						InsertAtBegin(value);
						break;
				case 2:
						System.out.print("Enter the value Insert at End");
						value=sc.nextInt();
						InsertAtEnd(value);
						break;				
				case 3:
						display();
						break;
				case 4:
						System.exit(0);

				default:
						System.out.print("Invalid choice");
				}
		}while(ch!=4);
	}
}





