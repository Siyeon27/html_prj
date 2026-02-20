package day0811;

/**
 * if~else: 둘 중 하나의 코드를 실행해야 할 때 <br>
 * if( 조건식 ){ <br>
 * 	조건에 맞을 때 수행될 문장 <br>
 * } else {<br>
 * 	조건에 맞지 않을 때 수행될 문장<br>
 * }<br>
 */
public class TestIfElse {
	public static void main(String[] args) {
		//////////////////////숫자비교
		int num = 0;
		num = Integer.parseInt(args[0]);
		
		System.out.print(num + "은(는) ");
		
		if( num % 2 == 0 ) {
			System.out.println("짝수");
		} else {
			System.out.println("홀수");
		}
		
		//////////////////////문자열 비교
		System.out.print( args[1] + " " );
		
		if( args[1].equals("자바") || args[1].equals("java") || args[1].equals("Java") ) { // 자바, java, Java 비교
			System.out.println("자바 WORA, 완벽한 OOP 언어");
		} else {
			System.out.println("좋은 언어");
		}

		//////////////////////입력된 점수가 유효인지 무효인지 비교
		int score = Integer.parseInt(args[2]);
		
		if( score < 0 ) {
			System.out.println("0보다 작아서 실패");
		} else if( score > 100 ) {
			System.out.println("100보다 커서 실패");
		} else {
			System.out.println("유효점수");
		}
		
		if( 0 <= score && score <= 100 ) {
			System.out.println("유효점수");
		} else {
			System.out.println("무효점수");
		}
	}
}
