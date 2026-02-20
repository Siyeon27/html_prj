package day0818;

/**
 * this()를 사용한 생성자 호출
 */
public class ThisConstructor {
	
	public ThisConstructor() {
//		this(); //기본 생성자 호출: 재귀호출 가능성이 있다면 error
		this(2025); //생성자의 첫 번째 줄에서만 사용 가능
		System.out.println("기본 생성자");
	}
	
	public ThisConstructor(int i) {
		System.out.println("인자 있는 생성자");
	}
	
	public static void main(String[] args) {
		new ThisConstructor(10);
	}
}
