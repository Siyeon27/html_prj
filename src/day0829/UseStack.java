package day0829;

import java.util.Stack;

/**
 * LIFO를 구현한 Stack 사용
 */
public class UseStack {
	public UseStack() {
		//1. 생성 자식은 부모의 자원을 사용할 수 있다
		Stack<String> stack = new Stack<String>();
//		stack.add("헤헷");
		//값 할당
		System.out.println(stack.empty());
		stack.push("되세요");
		stack.push("즐거운 주말");
		stack.push("오늘은 금요일");
		
		Stack<String> stk2 = new Stack<String>();
		String item = "";
		
		while( !stack.empty() ) {//스택에 아이템이 존재하면
			item = stack.pop();
			stk2.push(item);//history
			System.out.println(stack.pop());
			System.out.println(item);
		}//end while
		
//		System.out.println(stack);
		System.out.println(stk2);
	}//UseStack 
	
	public static void main(String[] args) {
		new UseStack();
	}//main
}//class
