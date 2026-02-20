package day0821;

/**
 * 3차원 배열: 면, 행, 열로 구성된 배열
 * 면의 수: 배열명.length<br>
 * 행의 수: 배열명[면의 번호].length<br>
 * 열의 수: 배열명[면의 번호][행의 번호].length<br>
 */
public class UseArray3 {
	public UseArray3() {
		//1. 기본형 형식: 데이터형[][][] 배열명 = new 데이터형[][][]{ { {값},{},{} }, { {값},{},{} } }
		int[][][] arr3 = { { {1,2,3} , {4,5,6 } } , { {7,8,9} , {10,11,12} } };
		
		System.out.printf("%d면, %d행, %d열\n", arr3.length, arr3[0].length, arr3[0][0].length);
		
		//2. 값 사용
		//면 - index, 행 - index, 열 - index
		for(int i = 0; i < arr3.length; i++) {
			System.out.println(i + "면 시작");
			for(int j = 0; j < arr3[i].length; j++) {
				System.out.println(j + "행 시작");
				for(int k = 0; k < arr3[i][j].length; k++) {
					System.out.printf("arr[%d][%d][%d]=%d\t", i, j, k, arr3[i][j][k]);
				}
				System.out.println(j + "행 끝");
			}
			System.out.println(i + "면 끝");
		}
		
		//고급for문
		//3차원 배열의 한 면은 이차원 배열
		for(int[][] arr2 : arr3) {
		//이차원 배열의 한 행은 일차원 배열
			for(int[] arr : arr2) {
		//일차원 배열의 열은 단일형
				for(int ele : arr) {
					System.out.printf("%d\t", ele);
				}
				System.out.println();
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		new UseArray3();
	}
}
