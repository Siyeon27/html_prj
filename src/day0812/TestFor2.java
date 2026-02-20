package day0812;

/**
 * 다중 for 사용<br>
 * 문법)<br>
 * 	for( 초기값; 조건식; 증/감소식){<br>
 * 		for( 초기값; 조건식; 증/감소식){<br>
 * 			다중 for 영역<br>
 * 		}<br>
 * 		단일 for 영역<br>
 * 	}<br>
 */
public class TestFor2 {
	public static void main(String[] args) {
		for(int i = 0; i < 5; i++) {
			for(int j = 0; j < 5; j ++) {
				System.out.println("i = " + i + ", j = " + j);
			}
		}
		
		System.out.println("구구단 전체 단 출력");
		
		for(int i = 2; i < 10; i++) {
			System.out.println(i + "단이 시작");
			for(int j = 1; j < 10; j++) {
				System.out.println( i + " x " + j + " = " + i*j);
			}
			System.out.println(i + "단이 끝");
		}
		
		for(int i = 0; i < 4; i ++) {
			for(int j = 0; j < i + 1; j++) {
				System.out.print(i + " " + j + " ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i = 0; i < 4; i ++) {
			for(int j = i + 1; j < 5; j ++) {
				System.out.print(i + " " + j + " ");
			}
			System.out.println();
		}
	}
}
