package day0813;

/**
 * instance ( member ) variable <br>
 * 객체화하여 사용하는 변수, 자동 초기화, 객체마다 같은 이름의 변수를 가지고 있다
 */
public class UseInstanceVariable {
	//1. 변수의 선언) default value로 자동초기화
	private int i;
	private char c;
	private double d;
	private boolean b;
	
	public static void main(String[] args) {
		//instance 변수는 직접 사용할 수 없음
//		System.out.println(i);
		//클래스 명으로도 사용할 수 없다
//		System.out.println(UseInstanceVariable.i);
		
		//2. instance 변수를 쓰기 위해선: 객체화를 한다
		// instance vaiable이 생성되는 객체에 member로 들어간다
		//문법) 클래스명 객체명 = new 클래스명();
		UseInstanceVariable uiv = new UseInstanceVariable();
		UseInstanceVariable uiv2 = new UseInstanceVariable();
		
		System.out.println("uiv 객체의 주소: " + uiv);
		
		//3. 객체에 포함된 변수를 사용
		uiv.i = 2025;
		
		//4. 값 사용) 객체에 포함된 변수를 사용
		System.out.println("uiv.i= " + uiv.i);
		System.out.println("uiv2.i= " + uiv2.i);
		
		System.out.println("uiv.c= " + uiv.c);
		System.out.println("uiv.d= " + uiv.d);
		System.out.println("uiv.b= " + uiv.b);
	}
}
