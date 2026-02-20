package day0825;

public class TestSub extends TestSuper {
	int i; // 부모와 같은 이름의 변수 선언
	
	public TestSub() {
		this(30);
//		super();
//		this(20);
//		System.out.println(i + " j = " + super.j + ", this.j = " + this.j + ", "
//				 + super.i);
		System.out.println("자식 클래스의 기본 생성자");
	}
	
	public TestSub(int i) {
		super.i = i;

		System.out.println("자식 클래스의 매개변수 있는 생성자 " + i);
	}
}
