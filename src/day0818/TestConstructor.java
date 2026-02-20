package day0818;

/**
 * 생성자 연습<br>
 * 코드에서 생성자를 하나도 정의하지 않으면 compiler가 기본 생성자를 만들어준다<br>
 * overload 된다 ( 매개변수만 다르게 작성 )<br>
 * 개발자가 생성자를 하나라도 정의하면 기본 생성자를 compiler는 만들어주지 않음<br>
 * 메소드 호출하는 문법으로 직접 호출할 수 없음( new에 의해서만 호출됨 )<br>
 * this(), super()로 생성자를 호출할 수 있다
 */
public class TestConstructor {
	public TestConstructor() {
		System.out.println("default constructor");
	}
	
	public TestConstructor(int i) {
		this();
		System.out.println("Overloading된 생성자 " + i);
		method();
	}
	
	public void method() {
		System.out.println("instance method");
	}
	
	public static void main(String[] args) {
		new TestConstructor(10);
	}
}
