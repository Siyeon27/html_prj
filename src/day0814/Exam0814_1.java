package day0814;

/**
 * method는 instance method로 만들고 일을 제공하는 클래스와 제공하는 일을 사용하는 클래스로 구분하여 코드를 작성하고 실행
 * class diagram으로 그려보기
 * 1. 정수를 입력받는 method를 만들고 입력값이 0이면 숫자를 0에서부터 9까지 콘솔에 출력
 *  입력값이 1이면 알파벳 A~Z까지 콘솔에 출력
 *  입력값이 2라면 알파벳 a~z까지 콘솔에 출력
 *  0 1 2가 아니라면 숫자(0~9)를 출력
 *  2. 단을 입력받아 구구단을 콘솔에 출력하는 method 작성
 *  3. 구구단 전체 단을 출력하는 method 작성(2번 method와 overload 되도록)
 *  4. 알파벳 소문자 전체를 거꾸로 출력하는 method 작성(z~a)
 */
public class Exam0814_1 {
	public void printOrd(int menuNum) {
		System.out.println("======문제 1======");
		if(menuNum == 0) {
			for(int i = 0; i < 10; i++) {
				System.out.print(i + " ");
			}
		} else if(menuNum == 1) {
			for(int i = 65;  i < 91; i ++) {
				System.out.print((char)i + " ");
			}
		} else if(menuNum == 2){
			for(int i = 97; i < 123; i++) {
				System.out.print((char)i + " ");
			}
		} else {
			for(int i = 0; i < 10; i++) {
				System.out.print(i + " ");
			}
		}
		
		System.out.println();
	}
	
	public void printMulTable() {
		System.out.println("======문제 2======");
		for(int i = 2; i < 10; i++) {
			for(int j = 1; j < 10; j++) {
				System.out.printf("%d x %d = %d\t", i, j, i*j);
			}
			System.out.println();
		}
	}
	
	public void printMulTable(int num) {
		System.out.println("======문제 3======");
		if(num < 1 || num < 10) {
			for(int i = 1; i < 10; i++) {
				System.out.printf("%d x %d = %d\t", num, i, num*i);
			}
		} else {
			System.out.print("잘못된 입력입니다");
		}
		System.out.println();
	}
	
	public void printReverse() {
		System.out.println("======문제 4======");
		for(int i = 122; i > 96; i--) {
			System.out.print((char)i + " ");
		}
	}
}
