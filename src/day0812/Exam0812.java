package day0812;

/**
 * 1. 구구단 전체 단을 출력하는 코드
 * 	2x1 = 1 3x1 = 3 ~ 9 x 1 = 9
 * 2. 아래와 같은 형채로 출력될 수 있도록 for문 구성
 *  0
 *   1
 *    2
 *     3
 *  3. 1~100까지의 수 중 3의 배수 합을 누적 합한 결과를 출력
 *  4. 8월달 달력 출력
 */
public class Exam0812 {
	public static final int MON = 4;
	public static final int TUE = 5;
	public static final int WED = 6;
	public static final int THU = 0;
	public static final int FRI = 1;
	public static final int SAT = 2;
	public static final int SUN = 3;
	
	public static void main(String[] args) {
		System.out.println("======문제1======");
		
		for(int i = 1; i < 10; i++) {
			for(int j = 2; j < 10; j ++) {
				System.out.print(j + " x " + i + " = " + j*i + "\t");
			}
			System.out.println();
		}

		System.out.println("======문제2======");
		
		for(int i = 0; i < 6; i ++) {
			for(int j = 1; j < i + 1; j++) {
				System.out.print(" ");
			}
			System.out.println(i);
		}

		System.out.println("======문제3======");
		
		int total = 0;
		
		for(int i = 1; i < 101; i++) {
			if(i % 3 == 0) {
				total += i;
			}
		}
		
		System.out.println("3의 배수 총합: " + total);
		
		System.out.println("======문제4======");
		
		System.out.println("=====================8월달 달력======================");
		System.out.println("일\t월\t화\t수\t목\t금\t토");
		
		System.out.print("\t\t\t\t");
		
		for(int i = 1; i < 32; i ++) {
			int flag = i % 7;
			
			switch (flag) {
			case MON : System.out.print("\t" + i); break;
			case TUE : System.out.print("\t" + i); break;
			case WED : System.out.print("\t" + i); break;
			case THU : System.out.print("\t" + i); break;
			case FRI : System.out.print("\t" + i); break;
			case SAT : System.out.println("\t" + i); break;
			case SUN : System.out.print(i);
			}
		}
	}
}
