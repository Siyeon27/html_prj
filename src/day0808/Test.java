package day0808;

public class Test {
	/**
	char의 Wrapper class인 Character class의 사용
	*/
	public static void main(String[] args) {
		char minValue = Character.MIN_VALUE;
		char maxValue = Character.MAX_VALUE;
		System.out.println( " 문자: " + " [ " + minValue+ " ]  [ " + maxValue + " ] " ); //unicod 값 65에 대응되는 문자 출력
		
		long st = System.currentTimeMillis();
		int total = 0;
		for(int i = 0; i < 500; i++) {
			total += i;
			System.out.println("total = " + total + ", i = " + i);
		}
		System.out.println("결과값: " + total);
		long et = System.currentTimeMillis();
		System.out.println((et - st) + "ms");
	}
}
