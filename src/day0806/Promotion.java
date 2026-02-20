package day0806;
/**
자동 형 변환
*/
class  Promotion{
	public static void main(String[] args) {
		byte b = 10; //4 byte의 literal이 1byte로 축소되어 할당. demotion
		byte b2 = 20;//4 byte의 literal이 1byte로 축소되어 할당. demotion
		
		int result = 0;
		result = b + b2; // promotion 발생, byte + byte = int
		System.out.println( b + " + " + b2 + " = " + result );
		
		//byte + byte = int, short + short = int, byte + short = int, char + char = int
		//int + logn = long, int가 long으로 변환되어 long끼리 연산되고, 결과는 long으로 나온다
	}//main
}//class
