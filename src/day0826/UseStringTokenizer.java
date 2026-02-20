package day0826;

import java.util.StringTokenizer;
//다른 클래스의 static 변수 (constant), method를 직접 사용할 땐 static imort

public class UseStringTokenizer {
	public void useStringTokenizer() {
		String data = "자바 오라클 JDBC HTML CSS JavaScript";
		
		//1. 생성
		//대상 문자열을 공백으로 토큰을 구분하는 객체화
		StringTokenizer stk = new StringTokenizer(data);
		System.out.println(stk);
		//2. 일 사용
		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
//		
//		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
//		
//
//		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
//		
//		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
//		
//		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
//		
//		System.out.println("토큰의 수: " + stk.countTokens());
//		System.out.println(stk.hasMoreTokens());
//		System.out.println(stk.nextToken());
		
		//똑같은 코드를 여러번 작성할 때에는 반복문을 사용
		while(stk.hasMoreTokens()) {
			System.out.println(stk.nextToken());
		}
	}
	
	public void useStringTokenizer2() {
		String data = "Java SE,Oracle DBMS,JDBC,HTML.CSS.JavaScript,Java EE,XML.JSON";
		//,를 구분 문자열(delims)로 토큰을 생성하는 생성자
//		StringTokenizer stk = new StringTokenizer(data, ",.J", false);
		//delims 들을 토큰으로 취급할 것인지를 정하는 생성자
		StringTokenizer stk = new StringTokenizer(data, ",.J", false);
		
		String token = "";
		
		while(stk.hasMoreTokens()) {
			token = stk.nextToken();
			System.out.println(token);
		}
	}
	
	//String data = "서울시 강남구 역삼동,서울시 동대문구 동대문동,인천시 부평구 부평동.개포동 강남구 서울시~서초동 서울시";
	//위의 데이터를 String 배열로 만들어서 반환하는 일을 하는 method 작성하고 호출하는 곳에서
	//배열을 ㅂ다아서 모든 방의 값을 출력하고 서울시의 개수를 출력하는 일
	
	public String[] returnArray(String data) {
		int index = 0;
		data = "서울시 강남구 역삼동,서울시 동대문구 동대문동,인천시 부평구 부평동.개포동 강남구 서울시~서초구 서울시 서초동";
		
		StringTokenizer stk = new StringTokenizer(data, ",.~");
		String[] addressArray = new String[stk.countTokens()];
		
		while(stk.hasMoreTokens()){
			addressArray[index] = stk.nextToken();
			index++;
		}
		
		return addressArray;
	}
	
	public void countSeoul(String[] inputArray) {
		int result = 0;
		
		for(String ele : inputArray) {
			System.out.println(ele);
			
			if(ele.contains("서울시")) {
				result++;
			}
			
		}
		
		System.out.printf("데이터 중 서울시는 [%d]개", result);
	}
	
	public static void main(String[] args) {
		UseStringTokenizer ust = new UseStringTokenizer();
		ust.useStringTokenizer();
		
		System.out.println("----------------------------------------------");
		ust.useStringTokenizer2(); 
		
		String input = "";
		String[] address = ust.returnArray(input);
		
		ust.countSeoul(address);
		
		UseMath um = new UseMath();
	}
}
