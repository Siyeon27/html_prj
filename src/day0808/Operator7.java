package day0808;

/**
 * 대입연산자<br>
 * =, <br>
 * +=, -=, *=, /=, %=, <br>
 * <<=, >>=, >>>=, <br>
 * &=, |=, ^=
 */
public class Operator7 {

	public static void main(String[] args) {
		int i = 8;
		
		i = 7;
		
		i += 2; // i = i + 2
		i -= 3; // i = i - 3
		i *= 2;// i = i * 2
		i /= 4; // i = i / 4
		i %= 2; // i = i % 2
		
//		double d = 8;
//		d /= 3;
		
		//쉬프트 대입
		i = 6;
		i <<= 3;
		i >>= 2;
		i >>>= 1;
		
		//비트 논리 대입
		i &= 12; // i = 0110 & 1100 = 0100
		i |= 9; // i = 0100 | 1001 = 1101
		i ^= 10; // i = 1101 ^ 1010 = 0111
		
		double d = 0.0D;
		d = 8 / 3D;
		
		System.out.println( i );
		System.out.println( d );
	}//main
}//class
