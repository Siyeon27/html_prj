package day0828;

import java.text.DecimalFormat;

/**
 * 숫자(1234)를 문자열(1,234)로 변경
 */
public class UseDecimalFormat {
	public UseDecimalFormat() {
		int num = 2_500_000; //JDK 1.7부터 추가된 문법, _는 System.out.println으로 출력할 때
		//출력되지 않고 값만 출력됨
		
		System.out.println(num);
		
		//0패턴
		DecimalFormat df = new DecimalFormat("0,000,000,000");
		//#패턴
		DecimalFormat df2 = new DecimalFormat("#,###,###,###");
		
		int temp = 2025;
		System.out.println(df.format(temp));
		System.out.println(df2.format(temp));
		
		double temp2 = 2025.0828;
		DecimalFormat df3 = new DecimalFormat("0,000,000,000.00"); // 소숫점의 자릿수도 설정 가능
		
		System.out.println(df3.format(temp2));
		
		DecimalFormat df4 = new DecimalFormat("#,###"); // 3자리마다 알아서 ,를 넣어서 출력해줌
		System.out.println(df4.format(1));
		System.out.println(df4.format(2025));
		System.out.println(df4.format(1111111));
	}//UseDecimalFormat
	
	public static void main(String[] args) {
		new UseDecimalFormat();
	}//main
}//class
