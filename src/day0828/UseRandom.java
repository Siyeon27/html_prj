package day0828;

import java.util.Random;

/**
 * 난수를 얻기 위한 클래스
 */
public class UseRandom {
	public UseRandom() {
		Random r = new Random(); //난수 셋 생성
		Random r2 = new Random(2023L); // 시드 랜덤 셋 생성
		
		System.out.println(r.nextInt()); // 다음 수 예측 가능
		System.out.println(r2.nextInt());

		int i = r.nextInt();
		System.out.println("발생한 수: " + i);
		System.out.println("범위의 수: " + i % 10);
		System.out.println("범위의 수를 양수로 얻기: " + Math.abs(i % 10));
		
		int j = r.nextInt(10);
		System.out.println("범위의 수 얻기: " + j);
		
		// 실수 난수
		double d = r.nextDouble();
		System.out.println("발생한 수: " + d);
		System.out.println("발생한 수 > 범위의 수: " + d * 10);
		System.out.println("발생한 수 > 범위의 수 > 정수: " + (int)(d * 10));
		
		//불린 난수
		boolean flag = r.nextBoolean();
		boolean flag2 = r.nextBoolean();
		
		System.out.println(flag);
		System.out.println(flag2);
	}
	public static void main(String[] args) {
		new UseRandom();
	}//main
}//class
