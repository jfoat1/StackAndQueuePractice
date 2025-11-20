package driver;

public class DoublyLinkedList<T extends Comparable<T>> 
{
	private Node<T> header; 
	private Node<T> tail; 
	
	public DoublyLinkedList()
	{
		this.header = null;
		this.tail = null; 
	}
	
	public Node<T> getHeader()
	{
		return this.header; 
	}
	
	public Node<T> getTail()
	{
		return this.tail;
	}
	
	public boolean isEmpty()
	{
		if(this.header == null)
		{
			return true;
		}
		else
		{
			return false; 
		}
	}
	
	public int length()
	{
		if(this.isEmpty())
		{
			return 0; 
		}
		else 
		{
			int counter = 1; 
			Node<T> currNode = header; 
			while(currNode.getNextNode() != null)
			{
				currNode = currNode.getNextNode();
				counter++; 
			}
			return counter; 
		}
	}
	
	public void print()
	{
		if(this.isEmpty())
		{
			System.out.println("This list is empty!");
			return; 
		}
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			System.out.print(currNode.getValue() + " ");
			currNode = currNode.getNextNode();
		}
		System.out.println();
	}
	
	public boolean search(T value)
	{
		if(this.isEmpty())
		{
			return false; 
		}
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			if(currNode.getValue() == value)
			{
				return true;
			}
			currNode = currNode.getNextNode();
		}
		return false; 
	}
	
	public Node<T> searchNode(T value)
	{
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			if(currNode.getValue() == value)
			{
				return currNode;
			}
			currNode = currNode.getNextNode();
		}
		return null; 
	}
	
	public void delete(T value)
	{
		if(!this.search(value))
		{
			return; 
		}
		Node<T> n = this.searchNode(value);
		if(n == this.header && n == tail)
		{
			n.setNextNode(null);
			n.setPrevNode(null);
			this.header = null; 
			this.tail = null;
		}
		else if(n == header)
		{
			n.getNextNode().setPrevNode(null);
			this.header = n.getNextNode();
			n.setNextNode(null);
		}
		else if(n == tail)
		{
			n.getPrevNode().setNextNode(null);
			this.tail = n.getPrevNode();
			n.setPrevNode(null);
		}
		else
		{
			n.getPrevNode().setNextNode(n.getNextNode());
			n.getNextNode().setPrevNode(n.getPrevNode());
			n.setPrevNode(null);
			n.setNextNode(null);
		}
	}
	
	//This function implements an insertion sort to sort the 
	//list in ascending order. 
	public void sort()
	{
		if(this.isEmpty() || this.header == this.tail)
		{
			return; 
		}
		Node<T> currNode = this.header.getNextNode(); 
		while(currNode != null)
		{
			Node<T> prevNode = currNode.getPrevNode();
			Node<T> nextNode = currNode.getNextNode();
			while(prevNode != null && currNode.getValue().compareTo(prevNode.getValue()) < 0)
			{
				prevNode = prevNode.getPrevNode();
			}
			if(prevNode == null)
			{
				T temp = currNode.getValue(); 
				delete(temp);
				prepend(temp);
			}
			else if(prevNode.getNextNode() != currNode)
			{
				T temp = currNode.getValue();
				delete(temp);
				insertAfter(prevNode.getValue(), temp);
			}
			currNode = nextNode; 
		}
	}
	
	public void append(T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty())
		{
			this.header = n;
			this.tail = n; 
		}
		else
		{
			this.tail.setNextNode(n);
			n.setPrevNode(tail);
			this.tail = n; 
		}
	}
	
	public void prepend(T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty())
		{
			this.header = n;
			this.tail = n;
		}
		else
		{
			n.setNextNode(this.header);
			this.header.setPrevNode(n);
			this.header = n;
		}
	}
	
	public void insertAfter(T target, T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> beforeNode = this.searchNode(target);
			if(beforeNode.getNextNode() == null)
			{
				beforeNode.setNextNode(n);
				n.setPrevNode(beforeNode);
				this.tail = n; 
			}
			else
			{
				n.setNextNode(beforeNode.getNextNode());
				beforeNode.getNextNode().setPrevNode(n);
				beforeNode.setNextNode(n);
				n.setPrevNode(beforeNode);
			}
		}
	}
	
	public void insertBefore(T target, T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> afterNode = this.searchNode(target);
			if(this.header == afterNode)
			{
				n.setNextNode(afterNode);
				afterNode.setPrevNode(n);
				this.header = n; 
			}
			else
			{
				n.setPrevNode(afterNode.getPrevNode());
				afterNode.getPrevNode().setNextNode(n);
				afterNode.setPrevNode(n);
				n.setNextNode(afterNode);
			}
		}
	}
	
	public void removeAfter(T target)
	{
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> n = this.searchNode(target);
			if(n.getNextNode() == null)
			{
				return; 
			}
			if(n.getNextNode().getNextNode() == null)
			{
				n.getNextNode().setPrevNode(null);
				n.setNextNode(null);
				this.tail = n;
			}
			else
			{
				Node<T> freshNode = n.getNextNode().getNextNode();
				n.getNextNode().setNextNode(null);
				n.getNextNode().setPrevNode(null);
				freshNode.setPrevNode(n);
				n.setNextNode(freshNode);
			}
		}
	}
	
	public void removeBefore(T target)
	{
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> n = this.searchNode(target);
			if(n.getPrevNode() == null)
			{
				return; 
			}
			if(n.getPrevNode().getPrevNode() == null)
			{
				n.getPrevNode().setNextNode(null);
				n.setPrevNode(null);
				this.header = n;
			}
			else
			{
				Node<T> freshNode = n.getPrevNode().getPrevNode();
				n.getPrevNode().setNextNode(null);
				n.getPrevNode().setPrevNode(null);
				freshNode.setNextNode(n);
				n.setPrevNode(freshNode);
			}
		}
	}
}