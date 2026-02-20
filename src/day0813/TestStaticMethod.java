package day0813;

/**
 * static method: instance variable를 사용하지 않고 입력되는 값으로 업무를 처리해야하는 경우
 * 
 */
public class TestStaticMethod {
	//1. 업무를 구현할 method 정의
	/**
	 * 두 정수를 입력받아 콘솔에 출력하는 일을 하는 method
	 * @param num 수1
	 * @param num2 수2
	 */
	public static void plus(int num, int num2) {
		int result = 0;
		result = num + num2;
		System.out.println(num + " + " + num2 + " = " + result);
	}
	/**
	 * java application
	 * @param args 외부값
	 */
	public static void main(String[] args) {
		//2. method 호출: 매개변수의 데이터형, 갯수 주의
		//호출) method명(값,,,); 클래스명.method명(값,,,);
		plus(8, 13);
		TestStaticMethod.plus(8, 13);
	}
}
