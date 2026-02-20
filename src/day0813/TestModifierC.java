package day0813;

/**
 * package 접근 지정자를 가진 클래스
 */
class TestModifierC {
	public static void main(String[] args) {
		// public 접근지정자를 가진 TestModifierA 클래스의 변수를 사용
		TestModifierA tma = new TestModifierA();
		System.out.println("tma 객체 public " + tma.a);
		System.out.println("tma 객체 protected " + tma.b);
		System.out.println("tma 객체 default " + tma.c);
//		System.out.println("tma 객체 private " + tma.d); 접근 불가
		
		System.out.println("====================");
		
		// public 접근지정자를 가진 TestModifierB 클래스의 변수를 사용
		TestModifierB tmb = new TestModifierB();
		System.out.println("tmb 객체 public " + tmb.a);
		System.out.println("tmb 객체 protected " + tmb.b);
		System.out.println("tmb 객체 default " + tmb.c);
//		System.out.println("tmb 객체 private " + tmb.d); 접근 불가
	}
}
