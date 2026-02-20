package day0825;

/**
 * Local Class: 클래스를 지역변수처럼 사용할 때
 * 외부 클래스에서는 local class를 사용할 수 없다. method 안에서만 객체화하고 사용할 수 있다<br>
 * 안쪽 클래스에서는 외부 클래스의 인스턴스 변수나, method를 호출할 수 있다<br>
 * 안쪽 클래스에서는 지역변수나 parameter를 final이 붙어있는 것만 사용가능
 * 	JDK 1.8에서는 final이 붙어있지 않아도 final 붙어있는 것으로 간주하고 사용함
 * 		값 할당시 에러 발생
 */
public class LocalOuter {
	int outI;
	
	public LocalOuter() {
		System.out.println("바깥 클래스의 생성자");
	}//LocalOuter
	
	public void outMethod() {
		System.out.println("바깥 클래스의 method");
	}//outMethod
	
	public void method(int paramI, /*final*/ int paramJ) {
		int i = 2025;
		int j = 8;
		
		///지역 클래스가 실행됨
		class Local{
			int locI;
			
			public Local() {
				System.out.println("Local의 생성자");
			}//Local
			
			public void locMethod() {
				System.out.println("locMethod");
				//바깥 클래스의 instance variable, method는 호출 가능
				System.out.println(outI);
				outMethod();
				//지역 변수는 final이 선언된 변수만 사용할 수 있다
				System.out.println("paramI = " + paramI + ", paramJ = " + paramJ);
				System.out.println("i = " + i + ", j = " + j);
			}//locMethod
		}//class
		///지역 클래스 끝
		Local loc = new Local();
		
		System.out.println("method");
		System.out.println(loc.locI);
		loc.locMethod();
		
		System.out.println("method");
	}
	
	public static void main(String[] args) {
		LocalOuter lo = new LocalOuter();
		lo.method(5, 28);
	}
}
