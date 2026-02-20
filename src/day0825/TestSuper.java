package day0825;

public class TestSuper {
	int i;
	int j;
	
	public TestSuper() {
//		super();		
		i = 25;
		new TestSuper(i);
		
		System.out.println("부모 클래스의 기본 생성자");
	}//TestSuper
	
	public TestSuper(int i) {
		this.i = i;
		System.out.println("부모 클래스 매개변수 있는 생성자 " + i);
	}
}//class
