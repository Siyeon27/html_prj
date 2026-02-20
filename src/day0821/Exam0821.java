package day0821;

/**
 * 1. 학생 점수 구하기
 * 2. 이차원 배열 int[][]arr2 = new int [10][10]으로 생성한 후 값을 넣고 출력하기
 * 1 1 1 1 1 1 1 1 1 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 0 0 0 0 0 0 0 0 1
 * 1 1 1 1 1 1 1 1 1 1
 */
public class Exam0821 {
	int[][] arr2 = new int[10][10];
	
	public void Question2() {
		for(int i = 0; i < arr2.length; i++) {
			for(int j = 0; j < arr2[i].length; j++) {
				if(i == 0 || i == arr2.length - 1 || j == 0 || j == arr2[i].length - 1) {
					arr2[i][j] = 1;
				} else {
					arr2[i][j] = 0;
				}
				
				System.out.print(arr2[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		new Exam0821().Question2();
	}
}
