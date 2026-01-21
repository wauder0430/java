package com.test.java.collection;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Ex56_Queue {
	public static void main(String[] args) {
		
		//Ex56_Queue.java
		/*
		 	ADT, Abstract Data Type(추상적 자료형)
		 	- 배열 + 사용법을 용도에 맞게 구현
		 	- Stack
		 	- Queue
		 	
		 	Stack
		 	- 후입선출
		 	- LIFO, Last Input First Output
		 	ex) 메모리 구조
		 	ex) 되돌리기 Ctrl + Z, 다시하기 Ctrl + Y or Ctrl + Shift + Z
		 	ex) 브라우저 > 뒤로 가기, 앞으로 가기
		 	
		 	Queue
		 	- 선입선출
		 	- FIFO, First Input First Output
		 	ex) 줄서기
		 	
		*/
		
		//m1();	// Stack
		m2();	// Queue
	}

	private static void m2() {
		
		// Queue 인터페이스라 LinkedList로 만듦
		Queue<String> queue = new LinkedList<String>();
		
		// 1. 요소 추가하기
		// - boolean add(T value)
		queue.add("빨강");
		queue.add("노랑");
		queue.add("파랑");
		
		// 2. 요소 개수
		System.out.println(queue.size());   	//enqueue
		
		// 3. 요소 읽기
//		System.out.println(queue.poll());		//dequeue
//		System.out.println(queue.size());
//		
//		System.out.println(queue.poll());		
//		System.out.println(queue.size());
//		
//		System.out.println(queue.poll());		
//		System.out.println(queue.size());
//		
//		System.out.println(queue.poll());
		
//		while(!queue.isEmpty()) {
//			System.out.println(queue.poll());
//		}
		
		// 4. 요소 읽기
		System.out.println(queue.peek());
		
	}

	private static void m1() {
		
		Stack<String> stack = new Stack<String>();
		
		// 1. 요소 추가하기
		// - T push(T value)
		stack.push("빨강");
		stack.push("노랑");
		stack.push("파랑");
		
		// 2. 요소 개수
		System.out.println(stack.size());
		
		// 3. 요소 꺼내기 + 읽기
		// - T pop()
//		System.out.println(stack.pop());
//		System.out.println(stack.size());
//		System.out.println(stack.pop());
//		System.out.println(stack.size());
//		System.out.println(stack.pop());
//		System.out.println(stack.size());
		
//		int size = stack.size();
//		for(int i=0; i<size; i++) {
//			System.out.println(stack.pop());
//		}
	
//		while(!stack.isEmpty()) {
//			System.out.println(stack.pop());
//		}
		
		// 4. 빈배열
		System.out.println(stack.isEmpty());
		
		// 5. 요소 읽기
		System.out.println(stack.peek());  // 팝을 하기 전에 어떤 데이터가 나오는지 확인
		System.out.println(stack.size());
		
	}
}
