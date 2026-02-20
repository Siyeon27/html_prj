package day0806;
/**
	외부 클래스에 존재하는 Constant 사용해보기
	클래스명.constant명
*/
class UseConstant {
	public static void main(String[] args) {
		//System.out.println( MAX_SCORE ); 클래스 명 없이는 사용할 수 없음
		System.out.println( Constant.MAX_SCORE );
		
		//Java에서 제공하는 Wrapper class의 constant 사용
		System.out.println( Byte.MAX_VALUE );
		
		byte b = Byte.MIN_VALUE;
		System.out.println( b * 12 );
		
		
	}//main
}//class
