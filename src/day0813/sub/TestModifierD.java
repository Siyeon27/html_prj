package day0813.sub;

import day0813.TestModifierA;
//import day0813.TestModifierB; package 접근 지정자를 가진 클래스는 외부 패키지에서 접근할 수 없음

/**
 * 다른 패키지에 존재하는 클래스를 사용
 */
public class TestModifierD {
	public static void main(String[] args) {
		TestModifierA tma = new TestModifierA();
		System.out.println("tma 객체의 public: " + tma.a);
//		System.out.println("tma 객체의 protected: " + tma.b);
//		System.out.println("tma 객체의 default: " + tma.c);
//		System.out.println("tma 객체의 private: " + tma.d);
	}
}
