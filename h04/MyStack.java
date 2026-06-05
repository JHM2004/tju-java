/**
 * 
 */
package com.huawei.classroom.student.h04;

/**
 * MyStack类，栈的实现
 * @author Administrator
 *
 */
public class MyStack {
	private int[] data;
	private int top;
	private int capacity;
	
	/**
	 * 构造函数
	 * @param size 栈的容量
	 */
	public MyStack(int size) {
		this.capacity = size;
		this.data = new int[size];
		this.top = -1;
	}
	
	/**
	 * 弹出栈顶元素
	 * @return 栈顶元素
	 */
	public int pop() {
		if (isEmpty()) {
			throw new RuntimeException("Stack is empty");
		}
		return data[top--];
	}
	
	/**
	 * 将元素压入栈
	 * @param e 元素
	 */
	public void push(int e) {
		if (isFull()) {
			throw new RuntimeException("Stack is full");
		}
		data[++top] = e;
	}
	
	/**
	 * 判断栈是否为空
	 * @return true如果栈为空
	 */
	public boolean isEmpty() {
		return top == -1;
	}
	
	/**
	 * 判断栈是否已满
	 * @return true如果栈已满
	 */
	public boolean isFull() {
		return top == capacity - 1;
	}
}
