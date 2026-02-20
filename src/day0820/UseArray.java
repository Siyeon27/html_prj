package day0820;

/**
 * 일차원 배열: 행 하나에 열(요소, element, 방)로만 구성된 배열
 */
public class UseArray {
	public UseArray() {
		//1.) 선언 데이터형[] 배열명 = null;
//		int[] arr, b  = null; //배열 & 배열
//		int arr2[], b2; //배열 & int => 권장하지 않는 방법
		int[] arr = null;
		int arr2[] = null;
		
		//2.) 생성(선언과 생성 합칠 수 있음) 배열명 = new 데이터형[방의 개수];
//		-> heap에 동일 데이터형으로 배열의 방이 생성되고 그 주소를 저장
		arr = new int[4];
		arr2 = new int[5];
		// 선언과 생성을 한 번에 데이터면 ㄱㅊ
		int[] arr3 = new int[6];
		
		for( int i = 0; i < arr.length; i++ ) {
			System.out.println(i);
		}
		
		int sum = 0;
		for( int i = 0; i < arr.length; i++ ) {
			sum += i;                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                
		}
		System.out.println(sum);
		
		System.out.println(arr + " / 방의 수: " + arr.length);
		System.out.println(arr2 + " / 방의 수: " + arr2.length);
		
		//3.) 값 할당 배열명[방의 번호] = 값;
		arr[0] = 2025;
		arr[1] = 8;
		arr[2] = 20;
		arr[3] = 14;
		
		//4.) 값 사용 배열명[방의 번호]
		System.out.println(arr[0] + " / " + arr[1] + " / " + arr[2] + " / " + arr[3]);
		
		int[] score = new int[5];
		int total = 0;
		
		score[0] = 90;
		score[1] = 86;
		score[2] = 99;
		score[3] = 78;
		score[4] = 66;
		
		System.out.println("번호\t점수");
		System.out.println("----------");
		
		for(int i = 0; i < score.length; i++) {
			total += score[i];
			System.out.printf("%d\t%d\n", i+1, score[i]);
		}
		
		System.out.println("----------");
		System.out.printf("총점: [%d], 평균[%.2f]\n", total, (double)total/score.length);
		
		System.out.println("--------배열의 초기화--------");
		
		//문법) 데이터형[] 배열명 = {값,,,,};
//		int[] temp = {10, 20, 30, 40, 50, 60, 70, 80};
		int[] temp = new int[]{10, 20, 30, 40, 50, 60, 70, 80};
		System.out.println(temp.length);
		
//		for(int i = 0; i < temp.length; i++) {
//			System.out.println(temp[i]);
//		}
		
		//temp 배열의 방의 값을 마지막 방부터 처음 방까지 출력
		for(int i = temp.length; i > 0; i--) {
			System.out.println(temp[i - 1]);
		}
		
		//참조형 String으로 배열 생성
		String[] subject = new String[5];
		subject[0] = "Java SE";
		subject[1] = "Oracle DBMS";
		subject[2] = "JDBC";
		subject[3] = "HTML";
		subject[4] = "CSS";
		
		String[] subject2 = {"Java SE", "Oracle DBMS", "JDBC", "HTML", "CSS"};
		
		for(int i = 0; i < subject.length; i++) {
//			System.out.printf("[%-12s][%-12s]\n", subject[i], subject2[i]);
			
			//모든 과목을 출력하는데 짝수번째 방의 과목은 소문자로 출력
			if(i % 2 == 0) {
				System.out.printf("[%-12s][%-12s]\n", subject[i].toLowerCase(), subject2[i].toLowerCase());
			} else {
				System.out.printf("[%-12s][%-12s]\n", subject[i], subject2[i]);
			}
		}
		
		System.out.println("개선된 for의 사용");
		for(int element: score) {
			System.out.print(element + " ");
		}
		
		System.out.println("\n------------");
		for(String element : subject2) {
			System.out.print(element + " \n");
		}
		
		//split
		String data = "Java Oracle~.JDBC~.HTML~.JavaScript";
//		String[] temp2 = data.split("[.]"); //그냥 .은 못 자름
		String[] temp2 = data.split(" ");
		
		for(String element : temp2) {
			System.out.println(element);
		}
		
	}
	
	public static void main(String[] args) {
		new UseArray();
	}
}
