package driver;

public class Main {

	public static void main(String[] args) 
	{
		MyStack<Integer> stack = new MyStack<Integer>();
		stack.push(12);
		stack.push(54);
		stack.push(96);
		stack.push(25);
		stack.push(87);
		System.out.println("After pushing 12, 54, 96, 25, and 87:");
		stack.print(); 
		System.out.println("After pop(): returns --> " + stack.pop());
		System.out.print("New list: ");
		stack.print();
		System.out.println("After pop(): returns --> " + stack.pop());
		System.out.print("New list: ");
		stack.print();
		System.out.println("After peek(): returns --> " + stack.peek());
		System.out.print("New list: ");
		stack.print();
		System.out.println();
		
		MyQueue<Integer> queue = new MyQueue<Integer>();
		queue.enqueue(99);
		queue.enqueue(56);
		queue.enqueue(41);
		queue.enqueue(17);
		queue.enqueue(62);
		System.out.println("After enqueueing 99, 56, 41, 17, and 62:");
		queue.print();
		System.out.println("After dequeue(): returns --> " + queue.dequeue());
		System.out.print("New list: ");
		queue.print();
		System.out.println("After dequeue(): returns --> " + queue.dequeue());
		System.out.print("New list: ");
		queue.print();
		System.out.println("After front(): returns --> " + queue.front());
		System.out.print("New list: ");
		queue.print();
	}

}
