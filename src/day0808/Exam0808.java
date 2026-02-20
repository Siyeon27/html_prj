package day0808;

public class Exam0808 {
	public static final int INTEGER_MAX = Integer.MAX_VALUE;
	public static void main(String[] args) {
		int fN1, fNum2;
		fN1 = Integer.parseInt(args[0]);
		fNum2 = Integer.parseInt(args[1]);
		
		System.out.println("=====문제 1=====");
		System.out.println((fN1 > fNum2) ? fN1 : fNum2);
		
		int sNum1 = 0, sNum2 = 1, sNum3 = 2;
		int result = (sNum1 > sNum2) ? sNum2 : sNum1;
		result = (result > sNum3) ? sNum3 : result;
		//(num < num2) ? ((num < num3) ? num : num3) : ((num2 < num3) ? num2 : num3)
		
		System.out.println("=====문제 2=====");
		System.out.println(result);
		
		int temp = 10, temp2 = 20;
		
		System.out.println("=====문제 3=====");
		System.out.println(++temp + temp2--);
//		31이라고 예상. 왜냐하면 temp는 전위연산이르모 11로 계산되어 연산이 진행되지만 temp2는 후위연산이므로 연산이 진행된 후에 값이 하나 줄어들 것이므로 31일 것이다.
		System.out.println("temp: " + temp + ", temp2: " + temp2);
		
		System.out.println("=====문제 4=====");
		System.out.println(INTEGER_MAX>>15);
		//0111 1111 1111 1111 1111 1111 1111 1111
	}
}
