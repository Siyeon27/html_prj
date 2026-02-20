/**
 일반논리연산자: 여러 개의 관계 연산자를 붙여서 비교할 때
 &&(AND): 전항과 후항이 모두 true일 때만 true 반환
 || (OR): 전항과 후항이 모두 false일 때만 false 반환
*/
package day0807;

/**
 비트논리연산자: 비트를 합치거나, 분리할 때
 &(AND): 상위 비트와 하위 비트 모두 1일 때만 1 내림
 |(OR): 상위 비트와 하위 비트 모두 0일때만 0 내림
 ^(XOR): 상위 비트와 하위 비트 둘 중 하나만 1일 때 1 내림
*/
class Operator5 {
	public static void main(String[] args) {
		System.out.println( 8 > 7 && 7 < 8 );
		
		boolean flag = true, flag2 = false, flag3 = true, flag4 = false;
		System.out.println( "======&& ( AND ) &&======" );
		System.out.println( flag + " && " + flag3 + " = " + ( flag && flag3 ) ); //T
		System.out.println( flag + " && " + flag2 + " = " + ( flag && flag2 ) ); //F
		System.out.println( flag2 + " && " + flag + " = " + ( flag2 && flag ) ); //F
		System.out.println( flag2 + " && " + flag4 + " = " + ( flag2 && flag4 ) ); //F
		// 전항이 false라면 후항을 연산하지 않고 결과를 false로 만든다 (처리속도 향상)
		
		System.out.println( "======|| ( OR ) ||======" );
		System.out.println( flag + " || " + flag3 + " = " + ( flag || flag3 ) ); //T
		System.out.println( flag + " || " + flag2 + " = " + ( flag || flag2 ) ); //T
		System.out.println( flag2 + " || " + flag + " = " + ( flag2 || flag ) ); //T
		System.out.println( flag2 + " || " + flag4 + " = " + ( flag2 || flag4 ) ); //F
		// 전항이 true라면 후항을 연산하지 않고 결과를 true로 만든다
		
		flag = false;
		flag2 = false;
		boolean result = false;
		
		result = (flag = 3 > 2) && (flag2 = 4 < 5);
		System.out.println( flag + " && " + flag2 + " = " + result);
		
		
		result = (flag = 3 < 2) && (flag2 = 4 > 5);
		System.out.println( flag + " && " + flag2 + " = " + result);
		
		System.out.println( "========비트논리========" );
		int i = 19, j = 15;
		System.out.println( i + " & " + j + " = " + ( i & j ) );
		
		i = 16;
		j = 19;
		System.out.println( i + " | " + j +  " = " + ( i | j ) );
		
		System.out.println( i + " ^ " + j +  " = " + ( i ^ j ) );
	}
}
