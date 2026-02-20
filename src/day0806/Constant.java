package day0806;
/**
	변수를 상수처럼 사용할 때
	프로그램 안에서 기준 값을 저장하고 사용해야 할 때
*/
class Constant {
	//constant 선언: 필드에서만 가능
	public static final int MAX_SCORE = 100;
	public static final int MIN_SCORE = 0;
	
	public static void main(String[] args) {
		//public static final int MIN_SCORE = 0; constant는 local 선언 불가
		int myScore = 85;
		
		//MAX_SCORE = 101;//constant는 값 변경 불가
		
		//constant 명만 사용
		System.out.println( "최고점: " + MAX_SCORE + ", 최저점: " + MIN_SCORE );
		
		//클래스 명.constant명으로 사용
		System.out.println( "최고점에서 획득한 점수의 차: " + ( Constant.MAX_SCORE - myScore ) + "점" );
	}
}
