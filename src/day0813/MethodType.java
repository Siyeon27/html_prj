package day0813;

/**
 * method의 4가지 형태<br>
 * 	고정일, 가변일, 고정 값, 가변 값
 */
public class MethodType {
	/**
	 * 고정일: 반환형 없고 매개변수 없는 형<br>
	 * 	입력받는 값이 없어 호출하면 항상 같은 일을 함
	 */
	public void typeA() {
		System.out.println("고정일");
	}
	
	/**
	 * 가변일: 반환형 없고 매개변수 있는 형<br>
	 * 	입력받는 값에 따라 다른 일을 한다
	 * @param i 입력값
	 */
	public void typeB(int i) {
		System.out.println("가변일 i = " + i);
	}
	
	/**
	 * 고정값: 반환형 있고 매개변수 없는 형<br>
	 *  @return 13일
	 */
	public int typeC() {
		int day = 13;
		return day;
	}
	
	/**
	 * 가변값: 반환형 있고 매개면수 있는 형<br>
	 * @param d 실수값
	 * @return 캐스팅된 정수값
	 */
	public int typeD(double d) {
		return (int)d;
	}
	
	public static void main(String[] args) {
		//객체화: 클래스명 객체명 = new 클래스명();
		MethodType mt = new MethodType();
		for(int i = 0; i < 5; i++) {
			mt.typeA();
			mt.typeB(i);
		}
		
		//고정 값의 method는 값이므로 값이 사용되는 모든 코드에 다 사용할 수 있다
		int i = mt.typeC();
		System.out.println( "고정값: " + i );
		System.out.println( "고정값: " + mt.typeC() );
		System.out.println( "고정값: " + (mt.typeC() + 1 ) );
		
		//가변값의 method는 값이므로 값이 사용되는 모든 코드에 다 사용할 수 있다
		i = mt.typeD(8.13);
		System.out.println("가변값: " + i);
		System.out.println("가변값: " + mt.typeD(2025.08));
		System.out.println("가변값: " + (mt.typeD(2025.08) + 1 ) );
		
		Integer in = new Integer(10); //객체 생성 => 입력값이 instance variable 저장
		//instance method를 호출하면, 객체에 저장된 값이 나온다.
		byte b = in.byteValue();
		byte b2 = in.byteValue();
		byte b3 = in.byteValue();
		System.out.println(b + " " + b2 + " " + b3);
		
		double d = in.doubleValue();
		double d2 = in.doubleValue();
		double d3 = in.doubleValue();
		System.out.println(d + " " + d2 + " " + d3);
	}
}
