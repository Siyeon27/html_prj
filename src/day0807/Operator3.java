package day0807;
/**
쉬프트 연산자: 비트 밀기 연산자
<<(left shift): 비트를 왼쪽으로 밀어서 빈칸을 항상 0으로 채우는 연산자
>>(right shift): 비트를 오른쪽으로 밀어서 빈칸을 최상위 부호 비트에 따라 양수면 0을 채우고 음수면 1을 채운다
>>>(unsigned right shift): 비트를 오른쪽으로 밀어서 빈칸을 항상 0으로 채운다
사용법: 대상체, 연산자, 밀 칸 수. 쉬프트 연산자는 비트를 밀 방향을 나타냄
*/
class Operator3 {
	public static void main(String[] args) {
		int i = 25;
		System.out.println( i + " << 3 = " + ( i << 3 ) );
		
		i = 40;
		System.out.println( i + " >> 2 = " + ( i >> 2 ) );
		
		i = 50;
		System.out.println( i + " >>> 2 = " + ( i >>> 2 ) );
		
		i = 1;
		System.out.println( i + " << 32 = " + ( i << 32 ) ); // 31칸 시, int가 가질 수 있는 최대의 음수값이 나옴
		
		i = -1; // 1111 1111 1111 1111 1111 1111 1111 1111
		System.out.println( i + " >> 100 = " + ( i >> 100 ) );
		// 1111 1111 1111 1111 1111 1111 1111 1111
		System.out.println( i + " >>> 1 = " + ( i >>> 1 ) ); // int가 가질 수 있는 최대의 양수값이 나옴
		// 0111 1111 1111 1111 1111 1111 1111 1111
		
		//255가 되도록 비트 밀기
		System.out.println( i + " >>> 24 = " + ( i >>> 24 ) );
		
	}//main
}//class
