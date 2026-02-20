package day0807;
/**
산술 연산자: +, -, *, /, %(나눈 나머지)
*/
class Operator2 {
	public static void main(String[] args) {
		int i = Integer.MAX_VALUE;
		System.out.println( i + "를 2로 나눈 나머지 = " + ( i % 2 ) );
		
		int birthYear = 2002;
		System.out.println ( birthYear + "년은 " + ( birthYear % 12 ) );
		//생년을 12가지의 수로 만든다: 0 - 원숭이, 1 - 닭, 2 - 개, 3 - 돼지, 4 - 쥐, 5 - 소, 6 - 호랑이,
		//7 - 토끼, 8 - 용, 9 - 뱀, 10 - 말, 11 - 양
		
		System.out.println( 6 << 2 );
	}
}
