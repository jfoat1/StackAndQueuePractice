package driver;

public class MyQueue<T extends Comparable<T>> extends DoublyLinkedList<T> implements Queue<T> 
{
	public void enqueue(T value)
	{
		this.append(value);
	}
	
	public T dequeue()
	{
		Node<T> temp = this.getHeader();
		T value = temp.getValue(); 
		this.delete(value); 
		return value;
	}
	
	public T front()
	{
		return this.getHeader().getValue();
	}
}
