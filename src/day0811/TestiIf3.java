package day0811;

/**
 * 문자열의 비교(같은지만 비교, ==을 사용하지 말고, .equals method 사용)
 */
public class TestiIf3 {

	public static void main(String[] args) {
		System.out.println( args[0].equals("자바") );
		System.out.println( !args[0].equals("자바") );
		
		if( args[0].equals("자바") ) {
		}
		
		if( !args[0].equals("자바") ) {
			System.out.println("좋은 언어");
		}
		
		//main method 두 번재 arguments에 임의의 숫자를 입력하고 해당 숫자가 0~100 사이일때만 "유효점수"를 콘솔에 출력
		
		int score = Integer.parseInt(args[1]);
		
		//( -1 < score && score < 101 ), <는 한 번만 연산 , <=는 두 번 연산하므로 연산 가중치를 줄여주기 위해선 <를 사용해주는 것이 낫다
		if( 0 <= score && score <= 100 ) {
			System.out.println("유효점수");
		}
	}

}
