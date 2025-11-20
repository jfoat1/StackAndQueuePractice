package driver;

public class Node<T> 
{

	private T value; 
	private Node<T> nextNode;
	private Node<T> prevNode; 
	
	public Node()
	{
		this.value = null;
		this.nextNode = null; 
		this.prevNode = null;
	}
	
	public Node(T value)
	{
		this.value = value;
		this.nextNode = null;
		this.prevNode = null; 
	}
	
	public T getValue()
	{
		return this.value; 
	}
	
	public void setValue(T value)
	{
		this.value = value; 
	}
	
	public Node<T> getNextNode()
	{
		return this.nextNode; 
	}
	
	public void setNextNode(Node<T> n)
	{
		this.nextNode = n; 
	}
	
	public Node<T> getPrevNode()
	{
		return this.prevNode; 
	}
	
	public void setPrevNode(Node<T> n)
	{
		this.prevNode = n; 
	}
}