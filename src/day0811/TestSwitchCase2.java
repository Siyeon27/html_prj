package day0811;

import kr.co.sist.util.Zodiac;

/**
 * 
 */
public class TestSwitchCase2 {
	public static final int GRADE_A_PLUS = 10;
	public static final int GRADE_A = 9;
	public static final int GRADE_B = 8;
	public static final int GRADE_C = 7;
	public static final int GRADE_D = 6;
	public static void main(String[] args) {
//		int score = 59;
//		char grade = 'F';
//		
//		switch (score / 10) {
//		case GRADE_A_PLUS: 
//		case GRADE_A: grade = 'A'; break;
//		case GRADE_B: grade = 'B'; break;
//		case GRADE_C: grade = 'C'; break;
//		case GRADE_D: grade = 'D'; break;
//		default: grade = 'F';
//		}
		
		int score = 75;
		char grade = 64;
		
		switch (score / 10) {
		case GRADE_D: grade++;
		case GRADE_C: grade++;
		case GRADE_B: grade++;
		case GRADE_A: ;
		case GRADE_A_PLUS:grade++; break;
		default: grade+=6;
		}
		
		System.out.println(score + "점의 학점은 " + grade);
		
		int birthYear = 2025;
		int zodiacFlag = birthYear % 12;
		
		System.out.print(birthYear + " 년생은 ");
		switch ( zodiacFlag) {
		case Zodiac.MONKEY : System.out.print("원숭이"); break;
		case Zodiac.CHICKEN: System.out.print("닭"); break;
		case Zodiac.DOG: System.out.print("개"); break;
		case Zodiac.PIG: System.out.print("돼지"); break;
		case Zodiac.MOUSE: System.out.print("쥐"); break;
		case Zodiac.COW: System.out.print("소"); break;
		case Zodiac.TIGER: System.out.print("호랑이"); break;
		case Zodiac.RABBIT: System.out.print("토끼"); break;
		case Zodiac.DRAGON: System.out.print("용"); break;
		case Zodiac.SNAKE: System.out.print("뱀"); break;
		case Zodiac.HORSE: System.out.print("말"); break;
		default: System.out.print("양"); 
		}
		
		System.out.println("띠");
	}
}
