import java.util.Scanner;

public class BSTAIIOperations
{
	public static void main(String args [])
	{
		Scanner sc=new Scanner(System.in);
		BinarySearchTree bst=new BinarySearchTree();
		int choice,value;
		do
		{
			System.out.println("\n---Binary Search Tree Menu---");
			System.out.println("1. Insert element");
			System.out.println("2. Delete elment");
			System.out.println("3.Searc element");
			System.out.println("4.Inorder Traversal");
			System.out.println("5. Preorder Traversal");
			System.out.println("6.Postorder Traversal");
			System.out.println("7. Exit");
			System.out.println("Enter your choice: ");
			choice=sc.nextInt();
			switch(choice)
		{
			case 1:
					System.out.println("Enter value to insert: ");
					value=sc.nextInt();
					bst.insert(value);
					break;
			case 2:
						System.out.println("Enter value to delete:");
						value=sc.nextInt();
						bst.delete(value);
						break;
			case 3:		
						System.out.println("Enter value to search:");
						value=sc.nextInt();
						if(bst.search(value))
							System.out.println("Element found.");
						else
							System.out.println("Element not found.");
						break;
			case 4:
						System.out.println("Inorder Traversal:");
						bst.inorder();
						break;
			case 5:
						System.out.println("Preorder Traversal:");
						bst.preorder();
						break;
			case 6:
						System.out.println("Postorder Traversal:");
						bst.postorder();
						break;
			case 7:
						System.out.println("Exiting Program.");
						System.exit(0);
						break;
			default:
						System.out.println("Invalid Choice!Try again.");
		}			


		}while(choice != 7);
	}
}
class Node
{
	int data;
	Node left,right;
	public Node(int value)
	{
		data=value;
		left = right = null;
	}
}
class BinarySearchTree
{
	Node root;
	public BinarySearchTree()
	{
	root=null;
	}
	public void insert(int value)
	{
		root=insertRec(root,value);
	}
	private Node insertRec(Node root,int value)
	{
		if(root==null)
		{
			return new Node(value);
		}
		if(value<root.data)
		{
			root.left=insertRec(root.left,value);
		}
		else if(value>root.data)
		{
			root.right=insertRec(root.right,value);
		}
		return root;
	}


	public void delete(int value)
	{
		root=deleteRec(root,value);
	}
	private Node deleteRec(Node root, int value)
	{
		if(root == null)
		{
			System.out.println("Element not found!");
			return null;
		}
		if(value < root.data)
		{
			root.left = deleteRec(root.left, value);
		}
		else if(value > root.data)
		{
			root.right = deleteRec(root.right, value);
		}
		else
		{
		if(root.left == null)
			return root.right;
		else if(root.right == null)
			return root.left;
		root.data=minValue(root.right);
		root.right=deleteRec(root.right,root.data);
		}
		return root;
	}
	
	private int minValue(Node root)
	{
		int minv=root.data;
		while(root.left !=null)
		{
			root=root.left;
			minv=root.data;
		}
		return minv;
	}
	public Boolean search(int value)
	{
		return searchRec(root,value);
	}
	private Boolean searchRec(Node root,int value)
	{
		if(root==null)
			return false;
		if(value==root.data)
			return true;
		return value<root.data? searchRec(root.left,value): searchRec(root.right,value);
	}
	public void inorder()
	{
		inorderRec(root);
		System.out.println();
	}
	private void inorderRec(Node root)
	{
		if(root!=null)
		{
			inorderRec(root.left);
			System.out.print(root.data + "");
			inorderRec(root.right);
		}
	}

	public void preorder()
	{
		preorderRec(root);
		System.out.println();
	}
	private void preorderRec(Node root)
	{
		if(root!=null)
		{
			System.out.print(root.data + "");
			preorderRec(root.left);
			preorderRec(root.right);
		}
	}

	public void postorder()
	{
		postorderRec(root);
		System.out.println();
	}
	private void postorderRec(Node root)
	{
		if(root!=null)
		{
			postorderRec(root.left);
			postorderRec(root.right);
			System.out.print(root.data + "");
		}
	}
}
