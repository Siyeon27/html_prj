package day0826;

import day0825.Fly;

/**
 * 익명 클래스의 사용
 */
public class UseAnonymousInnerClass {
	public void useFly(Fly fly) {
		System.out.println(fly.lift() + " / " + fly.thrust());
	}
	
	public static void main(String[] args) {
		//useFly 호출
		UseAnonymousInnerClass uaic = new UseAnonymousInnerClass();
		//오늘 한 번만 쓸 때
		uaic.useFly(new Fly() {
			
			@Override
			public String thrust() {
				return "추진력";
			}
			
			@Override
			public String lift() {
				return "양력";
			}
		});
	}
}
