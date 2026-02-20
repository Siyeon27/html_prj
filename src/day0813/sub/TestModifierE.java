package day0813.sub;

import day0813.TestModifierA;

/**
 * TestModifierA 클래스의 자식 클래스
 */
public class TestModifierE extends TestModifierA {
	public static void main(String[] args) {
		//상속 관계에 있을 때에는 자식 클래스로 객체화를 한다
		TestModifierE tme = new TestModifierE();
		System.out.println("tme public: " + tme.a); // 부모의 자원을 자식은 사용 가능: 코드의 재사용성 향상
		System.out.println("tme protected: " + tme.b);
//		System.out.println("tme default: " + tme.c);
//		System.out.println("tme private: " + tme.d);
	}
}
