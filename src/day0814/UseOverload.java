package day0814;

/**
 * Overload<br>
 * 하나의 클래스에서 같은 이름의 method를 여러개 만들기
 */
public class UseOverload {
	/**
	 * 콘솔에 별을 하나 출력
	 */
	public void printStar() {
		System.out.print("☆");
	}
	
	/**
	 * 입력되는 수만큼 콘솔에 별을 출력하는 일 <br>
	 * Overloading된 method<br>
	 * @param cnt 출력할 별의 개수
	 */
	public void printStar(int cnt) {
		for(int i = 0; i < cnt; i++) {
			System.out.print("★");
		}
	}
	
	public static void main(String[] args) {
		UseOverload uo = new UseOverload();
		
		uo.printStar();
		uo.printStar(10);
		
		System.out.println();
		System.out.println("==========================");
		
		for(int i = 0; i < 4; i++) {
			uo.printStar(i + 1);
			System.out.println();
		}
		
		System.out.println("==========================");
		
		for(int i = 1; i < 5; i++) {
			for(int j = 0; j < i; j++) {
				uo.printStar();
			}
			System.out.println();
		}
	}
}
