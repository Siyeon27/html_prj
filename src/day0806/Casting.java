package day0806;
/**
	강제 형 변환
	개발자가 원하는 데이터 형으로 일시적인 변환을 하는 것
*/
class Casting{
	public static void main(String[] args) {
		float f = (float)8.06;
		System.out.println( f );
		
		//강제 형 변환으로 값 손실이 일어나는 경우
		int i = 0;
		i = (int)f; // byte의 크기는 4바이트로 같으나 값이 정수와 실수로 다르기 때문에 error 발생
		System.out.println( "int i = " + i + ", float f = " + f );
		
		byte b = 10, b2 = 20, result = 0;
		result = (byte)(b + b2);
		System.out.println( result );
		
		char c = 'A';
		System.out.println( "unicode에 해당되는 문자가 출력: " + c + ", code 값: " + (int)c );
		
		//기본형 데이터형(값을 가짐) -> 참조형 데이터형(주소를 가짐)으로는 강제형 변환이 되지 않는다
//		String s = "8"; // 문자열의 8
//		int j = 0; // 정수 0
		// j = (int)s; 참조형(String)을 기본형(int)으로 변환할 수 없다. 반대도 마찬가지
		
		//boolean 형은 다른 데이터형으로 변환될 수 없음, boolean은 동일한 형으로만 형태변환이 되는데 별로 의미는 없다.
//		boolean bl = true, bl2 = false;
		
		//long l = (long)2147483648; Casting은 literal의 크기를 변환시킬 수 없음. literal은 4byte이므로 저장이 안 된다
		//2147483648L은 가능
		
	}//main
}//class
