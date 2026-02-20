package day0812;

/**
 *  while: 조건이 맞을 때 까지 돌아가는 반복문
 * 시작과 끝을 모를 때 사용
 * while ( 조건식){
 * 	반복수행 문장들
 * 	}
 */
public class TestWhile {
	public static void main(String[] args) {
		int i = 0;
		
		while(i < 10) {
			System.out.println(i);
			i++;
		}
		
		//while을 사용하여 구구단 5단 출력
		int num1 = 1;
		
		while(num1 < 10) {
			System.out.println("5 x " + num1 + " = " + 5*num1);
			num1++;
		}
	}
}
