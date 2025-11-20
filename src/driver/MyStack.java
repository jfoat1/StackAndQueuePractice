package driver;

public class MyStack<T extends Comparable<T>> extends DoublyLinkedList<T> implements Stack<T> 
{

	public void push(T value)
	{
		this.append(value);
	}
	
	public T pop()
	{
		Node<T> temp = this.getTail();
		T value = temp.getValue();
		this.delete(value);
		return value; 
	}
	
	public T peek()
	{
		return this.getTail().getValue();
	}
}
