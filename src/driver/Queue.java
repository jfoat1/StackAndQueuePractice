package driver;

public interface Queue<T> 
{
	public void enqueue(T value);
	
	public T dequeue();
	
	public T front();	
}
