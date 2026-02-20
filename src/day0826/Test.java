package day0826;

import day0825.Clark;
import day0825.Fly;

public class Test {
	public void useFly(Fly fly) {
		System.out.println(fly.lift() + " / " + fly.thrust());
	}//useFly
	
	public static void main(String[] args) {
		//useFly method 를 호출
		//1. 클래스객체화
		Test t = new Test();
		//2. FlyImpl 객체화(is a 관계의 클래스를 객체화)
		Fly fly = new FlyImpl();
		//3.Fly를 매개변수로 받는 method 호출
		t.useFly(fly);
		
		Clark superman = new Clark();
		t.useFly(superman);
		
		//Test와 FlyImpl은 has a 관계라고 함
		
//		Fly fly = new Fly() {
//			
//			@Override
//			public String thrust() {
//				return "추진력";
//			}
//			
//			@Override
//			public String lift() {
//				return "양력";
//			}
//		};
//		new Test().useFly(fly);
	}//main
}//class
