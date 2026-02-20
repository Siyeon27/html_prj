package day0812;

/**
 * for문의 다양한 형태
 */
public class TestFor3 {
	public static void main(String[] args) {
		//여러개의 초기값을 가지는 for 문
		for(int i = 0, j = 50, k = 10; i < 10; i ++, j --, k *= 2) {
			System.out.println("i: " + i + ", j : " + j + ", k: " + k);
		}
		
		//무한루츠
		for(int i = 0; ; i++) {
			System.out.println(i);
			if( i == 10) {
				break;//break 사요하면 가장 가까운 switch~case 반복문을 빠져나간다
			}
		}
		
//		for( ; ; ) {
//			System.out.println("안녕");
//		}
		
		//continue
		//1에서부터 100까지 짝수만 출력
		for(int i = 1; i < 101; i++) {
			System.out.println();//필수반복코드
			if( i % 2 == 1) {
				continue;
			}
			System.out.print("i " + i);//선택반복코드
		}
		
		
	}
}
