package day0821;

/**
 * 가변 배열: 행마다 열의 수가 다른 배열
 */
public class VariableArray {
	public VariableArray() {
		//1. 선언: 데이터형[][] 배열명 = null;
		int[][] arr2 = null;
		
		//2. 생성 배열명 = new 데이터형[행의 수][]; (열의 수 설정 x)
		arr2 = new int[5][];
		
		//3. 행마다 열 생성
		//1)배열명[행의 번호] = new 데이터형[열의 개수];
		//2)초기화(값이 있는 배열 생성) 배열명[행의 번호] = new 데이터형[]{값,,,};
		arr2[0] = new int[5];
		arr2[1] = new int[2];
		arr2[2] = new int[] {1, 2, 3, 4, 5, 6, 7};
		arr2[3] = new int[] {1, 2, 3};
		arr2[4] = new int[1];
		
		for(int i = 0; i < arr2.length; i++) {
			
			System.out.printf("arr2[%d]행의 열의 수: %d\n", i, arr2[i].length);
		}
		
		//4. 값할당
		arr2[0][0] = 2025;
		arr2[2][6] = 2025;
		
		//5. 값 사용
		for(int[] arr : arr2) {
			for(int ele : arr) {
				System.out.printf("%d\t", ele);
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		new VariableArray();
	}
}
