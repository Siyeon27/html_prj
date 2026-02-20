package day0825;

/**
 * Inner class(안긴 클래스)
 */
public class Outer {
	int outI;
	
	public Outer() {
		System.out.println("바깥클래스의 생성자");
	}//Outer
	
	public void outMethod() {
		System.out.println("바깥 클래스의 method");
		//안쪽 클래스의 자원을 사용할 수 없음
//		System.out.println(inI);
		System.out.println(this);
		
		//instance 영역(this 위에 동작하는 영역)
		//객체명.new를 this.new로 기술할 수 있고, this 위에서 method가 동작하기 때문에 this 자체도 생략 가능
		Inner in = new Inner();
		System.out.println(in.inI);
	}//outMethod
	
	//////////////////////////Inner class 시작//////////////////////////////////////////////////////////
	public class Inner{
		int inI;
		public Inner() {
			System.out.println("안쪽 클래스의 생성자");
		}
		
		public void inMethod() {
			System.out.println("안쪽 클래스의 method inI = " + inI);
			
			//바깥 클래스의 자원
			//안쪽 클래스에서는 바깥 클래스의 자원을 마음대로 사용할 수 있다
			System.out.println("outI = " + outI);
			outMethod();
		}//inMethod
	}//class
	//////////////////////////Inner class 끝//////////////////////////////////////////////////////////
	///
	public static void main(String[] args) {
		//1. 바깥 클래스를 객체화(바깥클래스명 객체명 = new 바깥 클래스 생성자())
		Outer out = new Outer();
		System.out.println("========" + out);
//		out.inMethod() // 바깥 클래스의 객체명으로는 안쪽 클래스의 자원을 사용할 수 없다
		//2. 안쪽 클래스를 객체화 바깥클래스명.안쪽클래스명 객체명 = 바깥클래스객체명.new 안쪽클래스생성자();
		/*Outer.*/Inner in = out.new Inner(); // 바깥 클래스명은 생략 가능
		in.inI = 2025;
		in.inMethod();
	}
}//class
