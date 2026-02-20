package day0807;
/**

*/
class Radix {
	public static void main(String[] args) {
		int binary = 0b00001010; //2진수는 0b를 붙여서 작성(읽기가 매우 어려움)
		int octal = 012; //8진수는 0을 붙여서 작성
		int decimal = 10; //10진수는 그냥 작성
		int hex = 0xa; // 16진수는 앞에 0x를 붙여 작성
		
		System.out.println( binary );
		System.out.println( octal );
		System.out.println( decimal );
		System.out.println( hex );
		
		System.out.println( binary + octal + decimal + hex ); //다 2진수로 바뀌어서 연산된 후 10진수로 바뀌어 출력됨
		
		decimal = 25;
		System.out.println( Integer.toBinaryString( decimal) );
	}
}
