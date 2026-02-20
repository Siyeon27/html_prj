package day0826;

/**
 * 긴 문자열을 다루는 클래스 사용(StringBuffer - 속도가 느림, 멀티 스레드에서 동시 접근을 막음,
 *  StringBuilder - 속도가 빠름, 멀티 스레드에서 동시접근 가능)
 */
public class UseString {
	public void useStringBuffer() {
		//1. 클래스로부터 객체 생성
		StringBuffer sb = new StringBuffer();//기본 16개의 문자를 저장하는 생성자를 사용
		StringBuffer sb2 = new StringBuffer(20);//기본 20개의 문자열을 저장하는 생성자를 사용
		StringBuffer sb3 = new StringBuffer("오늘은 입니다");//hello 문자열을 저장하는 생성자를 사용
		
		System.out.println(sb);
		System.out.println(sb2);
		System.out.println(sb3);
		
		//2. 클래스에서 제공하는 기능(일, method) 사용
		//값 붙이기
		int day = 26;
		double weight = 8.26;
		boolean flag = false;
		char c = 'A';
		String str = "안녕 하세요? 오늘은 화요일입니다.";
		
//		sb.append(day);
//		sb.append(weight);
//		sb.append(flag);
//		sb.append(c);
//		sb.append(str);
		sb.append(day).append(weight).append(flag).append(c).append(str);
		
		System.out.println(sb + " / " + sb.capacity() + " / " + sb.length());
		
		sb3.insert(4, "화요일");
		sb3.insert(4, 26);
		
		System.out.println(sb3);
		
		sb3.delete(4, 9);
		System.out.println(sb3);
		
		sb3.reverse();
		System.out.println(sb3);
		
		sb3.reverse();
		System.out.println(sb3);
	}//useStringBuffer
	
	public void useStringBuilder() {
		StringBuilder sb = new StringBuilder();//기본 16개의 문자를 저장하는 생성자를 사용
		StringBuilder sb2 = new StringBuilder(20);//기본 20개의 문자열을 저장하는 생성자를 사용
		StringBuilder sb3 = new StringBuilder("hello");//hello 문자열을 저장하는 생성자를 사용
		
		System.out.println(sb);
		System.out.println(sb2);
		System.out.println(sb3);
		
		//2. 클래스에서 제공하는 기능(일, method) 사용
		//값 붙이기
		int day = 26;
		double weight = 8.26;
		boolean flag = false;
		char c = 'A';
		String str = "안녕 하세요? 오늘은 화요일입니다.";
				
//		sb.append(day);
//		sb.append(weight);
//		sb.append(flag);
//		sb.append(c);
//		sb.append(str);
		sb.append(day).append(weight).append(flag).append(c).append(str);
				
		System.out.println(sb + " / " + sb.capacity() + " / " + sb.length());
		
		sb3.insert(4, "화요일");
		sb3.insert(4, 26);
		
		System.out.println(sb3);
		
		sb3.delete(4, 9);
		System.out.println(sb3);
		
		sb3.reverse();
		System.out.println(sb3);
		
		sb3.reverse();
		System.out.println(sb3);
	}//useStringBuilder
	
	public static void main(String[] args) {
		UseString us = new UseString();
		
		System.out.println("StringBuffer");
		us.useStringBuffer();
		
		System.out.println("StringBuilder");
		us.useStringBuilder();
	}//main
}//class
