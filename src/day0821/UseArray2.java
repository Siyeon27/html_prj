package day0821;

/**
 * 이차원 배열: 행과 열로 구성된 배열<br>
 * 헹의 수: 베열명,length<br>
 * 열의 수: 배열명[행의 번호].length
 */
public class UseArray2 {
	public void useArray2() {
		//1. 선언 데이터형[][] 배열명 = 0
		int[][] arr2 = null; //권장
		int arr3[][] = null;
		
		//2. 생성 배열명 = new데이터형[행의 수][열의 수]: 모든 방의 값은 초기화
		arr2 = new int[3][4];
		arr3 = new int [5][6];
		
		System.out.println(arr2);
		System.out.println(arr3);
		System.out.printf("arr2배열의 행 %d개, 열 %d개 \n", arr2.length, arr2[0].length);
		
		//3. 값 할당 배열명[행의 번호][열의 번호] = 값;
		arr2[0][0] = 2025;
		arr2[0][1] = 8;
		
		//4. 값 사용 배열명[행의 번호][열의 번호]
		System.out.println(arr2[0]); // 이차원 배열 안 일차원 배열의 시작 주소
		System.out.println(arr2[0][0] + " / " + arr2[2][3]);
		
		for(int i = 0; i < arr2.length; i++) {
			for(int j = 0; j < arr2[i].length; j++) {
				System.out.printf("arr2[%d][%d]=%-6d\t", i, j, arr2[i][j]);
			}
			System.out.println();
		}
		
		//개선된 for)
		//이차원 배열의 한 행은 일차원 배열로 이루어져 있다
		for(int[]arr : arr2) {
			//일차원 배열의 한 열은 단일형으로 이루어져 있다
			for(int element: arr) {
				System.out.printf("%-6d\t", element);
			}
			System.out.println();
		}
		
		System.out.println("-----------------매개변수로 행을 전달-----------------");
		
//		for(int i = 0; i < arr2.length; i++) {
//			this.rowProcess(arr2[i]);
//			System.out.println();
//		}
		
		for(int[] arr : arr2) {
			rowProcess(arr);
			System.out.println();
		}
		
	}
	
	/**
	 * 이차원 배열 받고싶다 => 매개변수를 이차원 배열로 선언
	 * 이차원 배열의 행을 받고싶다=> 매개변수를 일차원 배열로 선언
	 * 주소는 유일: method 안에서 값을 변경하면 원래 대상의 값이 변경된다
	 */
	public void rowProcess(int[] arr) {
		for(int ele : arr) {
			System.out.printf("%d\t", ele);
		}
	}
	
	public void useArray3() {
		//1. 선언 데이터형[][[] 배열명 = new 데이터형[][]{ {값,,}, {값,,}, {값,,} };
		int arr2[][] = new int[][] { {1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12} };
		
		System.out.printf("%d행 %d열\n", arr2.length, arr2[0].length);
		
		//2. 값 사용
		for(int[] arr : arr2) {//행 = 이차원 배열의 한 행은 일차원 배열로 이루어져 있음
			for(int ele : arr) {//열 = 일차원 배열의 열은 단일형
				System.out.printf("%d\t",ele);
			}
			System.out.println();
		}
		
	}
	
	
	
	public static void main(String[] args) {
//		new UseArray2().useArray2();
		
		UseArray2 ua2 = new UseArray2();
		ua2.useArray2();
		System.out.println("--------------기본형 형식의 사용---------------");
		ua2.useArray3();
		System.out.println("--------------기본형 형식의 사용---------------");
	}
}
