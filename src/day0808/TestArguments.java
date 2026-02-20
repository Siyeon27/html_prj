package day0808;

/**
 * main method에 arguments 받기
 */
public class TestArguments {
	
	public static void main(String[] args) {
		System.out.println(args[0]);
		System.out.println(args[1]);
		System.out.println(args[2]);

		System.out.println(args[0] + args[1]);
		
		//문자열을 숫자로 변경하여 연산에 사용할 수 잇음
		int i = Integer.parseInt(args[0]);
		int j = Integer.parseInt(args[1]);
		System.out.println(i + j);
		
//		int k = Integer.valueOf(args[0]); unboxing
	}
}
