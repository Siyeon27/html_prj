package day0825;

public class NestedOuter {
	int outI;
	static int outJ;
	
	public void outInsMethod() {
		System.out.println("바깥 클래스의 instance method");
	}
	
	public static void outStaMethod() {
		System.out.println("바깥 클래스의 static method");
	}
	
	////////Nested class 시작///////////////////////////////////////////
	static class Inner{
		//static을 붙여서 static으로만 구성해야한다
		static int inI;
		
		public static void inStaMethod() {
			System.out.println("안쪽 클래스의 method");
			//static 영역에선 instance 영역을 사용할 수 없다
			
			outJ = 2025;
			outStaMethod();
		}
	}
	////////Nested class 끝///////////////////////////////////////////
	public static void main(String[] args) {
		Inner.inI = 2025;
		Inner.inStaMethod();
	}//main
}//class
