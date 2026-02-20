package day0818;

/**
 * method의 매개변수가 기본형 데이터형을 parameter로 정의하면 값은 복사되어 전달된다
 */
public class CallByValue {
	/**
	 * 매개변수로 입력된 값을 변경하는 일
	 * @param i
	 * @param j
	 */
	public void swap(int i, int j) {
		int temp = 0;
		
		temp = i;
		i = j;
		j = temp;
		
		System.out.println("swap method 안 i = " + i + " j = " + j);
	}
	
	public static void main(String[] args) {
		CallByValue cbv = new CallByValue();
		
		int i = 2025;
		int j = 8;
		
		System.out.println("swap method 안 i = " + i + " j = " + j);
		
		cbv.swap(i, j);
	}
}
