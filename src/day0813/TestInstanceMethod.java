package day0813;

/**
 * instance method 사용<br>
 * 	-instance variable, static variable, local variable, parameter를 사용하여 업무를 구현할 때 사용하는 method<br>
 * 
 */
public class TestInstanceMethod {
	int day; // 자동 초기화
	
	/**
	 * 인스턴스 변수에 설정된 값을 콘솔에 출력하는 일
	 */
	public void printDay() {
		System.out.println(day + " 일");
	}
	public static void main(String[] args) {
		//printDay(): 직접 호출 불가
		//객체화
		
		TestInstanceMethod tim = new TestInstanceMethod();
		tim.printDay();
		
		tim.day = 13;
		tim.printDay();
		
		TestInstanceMethod tim2 = new TestInstanceMethod();
		tim2.printDay();
	}
}
