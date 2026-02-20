package day0805;


class UseConsoleOutput{
	public static void main(String[] args){
		//상수의 출력
		System.out.println( 2025 ); //정수 상수
		System.out.println( 2025.08 ); //실수 상수
		System.out.println( 'A' ); //문자 상수, 무조건 문자 하나만. 여러개 쓰면 에러가 난다.
		//System.out.println( 'AB' ); 이러면 오류
		System.out.println( '0' );
		System.out.println( '가' );
		System.out.println( "문자열 상수는 String 이라고도 합니다" ); //문자열 상수
		System.out.println( true ); //불린 상수
		
		//연산식: 연산된 결과가 출력
		System.out.println( 8 + 5 );
		//System.out.println( "8" * "5" ); error, 문자열은 연산되지 않음
		//문자열에 +를 사용하면 문자열끼리 붙인다.
		System.out.println( "8" + "5" );
		System.out.println( "8+5=" + 8 + 5 ); //문자열에 붙어있으면 무조건 85가 나옴
		System.out.println( "8+5=" + ( 8 + 5 ) ); //8+5=13이고 싶다면
		
		//주석
		//한 줄 주석: 코드 한 줄의 실행을 막아야 할 때 or 코드에 대한 부연설명
		/*여러줄 주석:	코드 여러 줄의 실행을 막을 때
				    부연 설명이 너무 길 때*/
		/**API 문서 주석(API Document 주석): API 문서를 만들 때 사용
										 클래스 위, field 위, method 위에 정의
		*/
	}//main
}//class
