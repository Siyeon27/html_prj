package day0825;

/**
 * 추상 클래스<br>
 * - 추상 method를 가진다<br>
 * - 직접 객체화를 할 수 없다
 */
public abstract class AbstractSuper {
	int i;//변수
	
	public AbstractSuper() {
		System.out.println("추상 클래스의 기본 생성자");
	}//생성자
	
	public void method() {
		System.out.println("일반 메소드");
	}// 메소드
	
	//추상 method : method body가 없어서 직접 호출은 불가, 구현의 강제성을 가지게 된다
	public abstract void methodA();
	public abstract int methodB(double d);
	
//	public static void main(String[] args) {
//		//추상 클래스는 직접 객체화될 수 없다
//		AbstractSuper as = new AbstractSuper();
//	}
}
