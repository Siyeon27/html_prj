package day0813;

/**
 * static ( class ) variable 사용<br>
 * -공용변수, class field 선언, 자동초기화, 외부 클래스에서도 사용 가능
 */
public class UseStaticVariable {
	// 1. 선언) 접근지정자 static 데이터형 변수명
	// static은 여기 클래스 뿐만 아니라 다른 클래스(패키지)에서도 사용할 수 있기 때문에
	// 선언만으로 error가 뜨지 않음
	// 그리고 지역 변수와 같은 이름을 쓸 수 있음
	public static int i;// 자동초기화: 정수 0
	public static char c;// 자동초기화: 문자 '\u0000'
	public static double d;// 자동초기화: 실수 0.0
	public static boolean b;// 자동초기화: 불린 false
	public static UseStaticVariable usv;// 참조형: null
	public static String s;// 잠초형: null
	public static int[] arr;// 참조형: null
	
	public static void main(String[] args) {
		//2. 값 할당): 클래스명.변수명 / 변수명
		UseStaticVariable.i = 13;
		
		
		//3. 값 사용) 값 할당을 하지 않으면 자동 초기화가 된다(default value가 할당된다)
		System.out.println("정수 변수 i: " + i);
		System.out.println("문자 변수 c: " + c);
		System.out.println("실수 변수 d: " + d);
		System.out.println("불린 변수 b: " + b);
		System.out.println("참조형 class: " + usv);
		System.out.println("참조형 String: " + s);
		System.out.println("참조형 array: " + arr);
		
		//공용 변수: 여러 객체가 하나의 변수를 사용하는 것
		//객체 생성: 클래스명 객체명 = new 클래스명(); 객체는 주소를 가짐
		UseStaticVariable usv2 = new UseStaticVariable();
		//특정 객체로 접근하여 변수의 값을 변경하더라도 다른 객체로 접근하면 변경된 값을 적용받음
		UseStaticVariable usv3 = new UseStaticVariable();
		usv2.i = 13;
		
		System.out.println(usv2 + "static 변수 " + usv2.i); // static은 공용이므로 올바른 문법은 아님(저기선 특정 객체만 가지고 있다는 의미로 쓰였음)
		// 같이 사용하는 의미로 변수를 사용해야 한다
		System.out.println(usv3.i);
	}
}
