package day0807;
/**
단항 연산자: unary operator
~, !, +, -, ++, --
*/
class Operator1 {
	public static final int NOW_YEAR = 2025;
	
	public static void main(String[] args) {
		//~ : tilde: 1의 보수 연산
		int i = 8, j = -7;
		System.out.println( "~" + i + " = " + ~i ); //~양수: 부호변경, 1 증가: -9
		System.out.println( "~" + j + " = " + ~j ); //~음수: 부호변경, 1 감소: 6
		
		// !(not): true <-> false 변경 연산
		i = 8;
		j = 7;
		
//		boolean result = ! ( i > j );
		
		//+: 형식적인 제공, 연산에 영향을 주지 않는다
		System.out.println( "+" + i + " = " + +i );
		j = -7;
		System.out.println( "+" + j + " = " + +j );
		
		//-: 2의 보수, 연산, 부호 바꿈 연산
		System.out.println( "-" + i + " = " + -i );
		System.out.println( "-" + j + " = " + -j );
		
		// ~ 를 사용하여 i를 -8로 만들어 출력하고, ~를 사용하여 j를 7로 만들어 출력하기
		System.out.println( ~i + 1 );
		System.out.println( ~j + 1 );
		
		++i;
		System.out.println("전위연산 후: " + i );
		i++;
		System.out.println("후위연산 후: " + i );
		i = i + 1;
		System.out.println("연산 결과 저장 후: " + i );
		
		--i;
		System.out.println("전위연산 후: " + i );
		i--;
		System.out.println("후위연산 후: " + i );
		
		//++나 --는 상수나 constant에는 사용할 수 없다
		//NOW_YEAR++
		
		//전위: 내 것 먼저. 단항 연산 이후 결과 값 대입
		int result2 = 0;
		result2 = ++i; 
		System.out.println( "전위 result: " + result2 + ", i: " + i );
		
		result2 = 0;
		
		//후위: 남의 것 먼저. 대입먼저 수행 후 단항 연산
		result2 = i++;
		System.out.println( "후위 result: " + result2 + ", i: " + i );
		
		System.out.println( "i: " + i + ", j: " + j );
		temp( ++i, j++ ); //다른 method에 대입할 때에도 전위와 후위는 다른 값을 대입한다
		System.out.println( "i: " + i + ", j: " + j );
	}//main
	
	public static void temp(int param, int param2){
		System.out.println("temp method에서 받은 i 값: " + param + ", j 값: " + param2 );
	}//temp method
}//class
