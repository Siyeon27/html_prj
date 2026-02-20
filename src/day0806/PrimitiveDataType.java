package day0806;
/**
기본형 데이터형: 변수에 값을 저장하는 데이터형
*/

class PrimitiveDataType {
	public static void main(String[] args) {
		//정수 상수를 저장하는 데이터 형: byte, short, int, long
		byte b = -128; // -128 ~ 127
		System.out.println( "byte: " + b );
		
		short s = 6; // -32768 ~ 32767
		System.out.println( "short: " + s );
		
		int i = 6; // -2147483648 ~ 2147483647
		System.out.println( "int: " + i );
		
		long l = 6; // 엄청 큰 값을 저장함 -9223372036854775808 ~ 9223372036854775807
		System.out.println( "long: " + l );
		
		//30억 예금 저장할 변수를 선언하고 할당한 후 출력
		long deposit = 3000000000L; // 형명시 필요 (literal의 크기를 늘려줌, 4바이트 이상일 때 필요)
		System.out.println( "deposit: " + deposit );
		
		
		System.out.println();
		System.out.println( "문자 상수를 저장할 수 있는 문자형 데이터형" );
		char c = 'A';
		char c2 = '0';
		char c3 = '가';
		
		char c4 = 44032; // unicode 값을 직접 할당할 수 있다. 직관적이지 못하므로 코드값을 넣는 것 보단 ''가 더 권고됨
		System.out.println( c + " / " + c2 + " / " + c3 + " / " + c4);
		
		System.out.println();
		System.out.println( "실수 상수를 저장할 수 있는 실수형 데이터형" );
		float f = 8.6F; // 실수 literal은 8byte가 기본 크기이고 float는 4byte의 크기이므로 그냥 할당하면 크기가 다르다. 따라서 error 발생 => 형명시를 통해 해결(F, f)
		double d = 8.6; // D 붙여도 되고 안 붙여도 됨
		System.out.println("Float: " + f + ", Double: " + d );
		
		System.out.println();
		System.out.println( "불린 상수를 저장할 수 있는 불린형 데이터형" );
		boolean bl = true;
		boolean bl2 = false;
		System.out.println("boolean: " + bl + ", " + bl2 );
	}//main
}//class
