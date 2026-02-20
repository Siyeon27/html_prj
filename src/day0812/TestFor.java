package day0812;

/**
 * 반복문( looping statement )<br>
 * for문: 시작과 끝을 알 때 사용하는 반복문<br>
 * 문법) <br>
 * for( 초기값; 조건식; 증/감소식){<br>
 * 	반복수행 문장들<br>
 * }<br>
 */
public class TestFor {
	public static void main(String[] args) {
		//0에서부터 9까지 1씩 증가하는 값을 출력하는 반복문 만들기
		for(int i = 0; i < 10; i += 1) {
			System.out.println("i: " + i);
		}
		
		//1에서부터 100까지 1씩 증가하는 값을 옆으로 출력하는 반복문
		for(int i = 0; i < 100; i++) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		
		//1에서부터 100까지 홀수만 옆으로 출력하는 반복문
		int cnt = 0;
		for(int i = 0; i < 100; i++) {
			if(i % 2 == 1) {
				System.out.print(i + " ");
			}
			cnt++;
		}
		System.out.println( "\n" + cnt + "번 반복");
		
		cnt = 0;
		for(int i = 1; i < 101; i +=2) {
			System.out.print(i + " ");
			cnt++;
		}
		System.out.println( "\n" + cnt + "번 반복");
		

		//1에서부터 100까지 짝수만 옆으로 출력하는 반복문
		for(int i = 1; i < 101; i ++) {
			if(i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println();
		
		//1에서부처 9까지 1씩 증가하는 반복문
		for(int i = 0; i < 10; i ++) {
			System.out.println(i * 2);
		}
		
		// main method arguments로 구구단을 입력받아서 입력된 구구단이 2~9단인 경우 해당 단의 구구단을 출력
		// 단, 2~9단이 아니면 "입력하신 단은 없습니다" 출력
		int inputVal = Integer.parseInt(args[0]);
		
		if(1 < inputVal && inputVal < 10) {
			for(int i = 1; i < 10; i++) {
				System.out.println(inputVal + " x " + i + " = " + (inputVal * i));
			}
		} else {
			System.out.println("입력하신 단은 없습니다");
		}
		
		//1에서부터 100까지 누적 합
		int total = 0;
		for(int i = 1; i < 101; i ++) {
			total += i;
		}
		System.out.println(total);
	}
}
