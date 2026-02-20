package day0827;

import static java.lang.System.currentTimeMillis;

import java.util.Date;

/**
 * 시스템의 날짜 정보를 얻기 위해 java.util.Date 클래스를 사용
 */
public class UseDate {
	public UseDate(){
		// java에서 유일하게 시간을 알고 있는 클래스의 method는 System.currentTimeMillis()
		long currentTime = currentTimeMillis();
		
		System.out.println(currentTime);
		
		//1. 객체 생성
		Date date = new Date(); // 시스템의 현재 정보 날짜를 알 수 있다
//		Date date2 = new Date(System.currentTimeMillis());//연산한 날짜정보
//																  초 분  일  월  년	 => 1년 후				
		Date date2 = new Date(System.currentTimeMillis() + (1000L*60*60*24*30*12));//연산한 날짜정보
		
		System.out.println(date);
		System.out.println(date2);
	}//UseDate
	
	public static void main(String[] args) {
		new UseDate();
	}
}
