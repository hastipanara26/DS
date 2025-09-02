import java.util.Scanner;


	
public class SinglyLinkedList1
{
	static Node head = null;
	static void insetAtBeginning(int value)	// Insert at beginning
	{

		Node newNode = new Node(value);
		newNode.next = head;
		head = newNode;
		System.out.println(value + "inserted at the beginning.");
	}
	static void insertAtEnd(int value)	// Insert at end
	{
		Node newNode = new Node(value);
		if (head == null)
		{
			head = newNode;
		}
		else
		{
			Node temp = head;
			while (temp.next != null)
				temp = temp.next;
			temp.next = newNode;
		}
		System.out.println(value + " inserted at the end.");
	}
	static void deleteFromBeginning()	// Delete from beginning
	{
		if (head == null)
		{
			System.out.println("List is empty. Nothing to delete.");
		}
		else
		{
			System.out.println("Deleted element from beginning: " + head.data);
			head = head.next;
		}
	}
		static void deleteFromEnd()
		{
			if (head == null)
			{
				System.out.println("List is empty. Nothing to delete.");
			}
			else if (head.next == null)
			{
				System.out.println("Deleted element from end: " + head.data);	
				head = null;
			}
			else 
			{
				Node temp = head;
				while (temp.next.next != null)
				{
					temp = temp.next;
				}
				System.out.println("Deleted element from end:" + temp.next.data);
				temp.next = null;
			}
		}
		static void display()
		{
			if (head == null)
			{
				
				System.out.println("List is empty.");
				return;

			}
			System.out.print("Linked List: ");
			Node temp= head;
			while (temp != null)
			{
				System.out.print(temp.data +" - >");
				temp = temp.next;
			}
			System.out.println("NULL");
		}
	
		public static void main(String [] args)
		{
			Scanner sc=new Scanner(System.in);
			int choice,value;
			do
			{
				System.out.println("\n*** Singly Linked List Menu ***");		
				System.out.println("1. Insert at Beginning");	
				System.out.println("2. Insert at End");	
				System.out.println("3. Delete from Beginning");	
				System.out.println("4. Delete from end");	
				System.out.println("5. Display List");	
				System.out.println("6. Exit");	
				System.out.println("Enter your choice (1-6):");	
				choice = sc.nextInt();
				
				switch(choice)
				{
	case 1: 
		System.out.print("Enter value at beginning:");
		value = sc.nextInt();
		insetAtBeginning(value);
		break;
	case 2:
			System.out.print("Enter value at end:");
			value = sc.nextInt();
			insertAtEnd(value);
			break;
	case 3:
			deleteFromBeginning();
			break;
	case 4:
			deleteFromEnd();
			break;
	case 5:
			display();
			break;
	case 6:
			System.out.println("Exiting program...");
	default:
			System.out.print("Invalid choice. Please try again.");
		}
	} while (choice !=6);
	}
}
class Node
{
	int data;
	Node next;

	Node(int value)
	{

		data = value;
		next = null;
	}
}







		









