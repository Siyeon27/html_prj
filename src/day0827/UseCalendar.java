package day0827;

import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 * Calendar 객체의 사용
 */
public class UseCalendar {
	public UseCalendar() {
		//1. 객체화
		Calendar cal = Calendar.getInstance();
		Calendar cal2 = new GregorianCalendar();
		
		System.out.println(cal);
		System.out.println(cal2);
		//2. method의 사용
		
		System.out.println(cal.get(1) + " / " + cal.get(0) + "<<<<<");
		System.out.println(cal.get(2) + " / " + cal.get(3) + "<<<<<");
		System.out.println(cal.get(4) + " / " + cal.get(5) + "<<<<<");
		System.out.println(Calendar.YEAR);
		
		StringBuilder calFormat = new StringBuilder();
		calFormat.append( cal.get(Calendar.YEAR) ).append("-").append(cal.get(Calendar.MONTH) + 1).append(" ")
		.append(cal.get(Calendar.DAY_OF_MONTH)).append("!!!!!")
		.append(cal.get(Calendar.AM_PM)).append(" ");
		
		//오전 오후 switch ~ case 사용
		switch (Calendar.AM_PM){
		case Calendar.AM: { System.out.println("오전입니다"); break; }
		case Calendar.PM: { System.out.println("오후입니다"); break; }
		}
		
		System.out.println(cal.get(Calendar.AM_PM) == Calendar.AM?"오전":"오후");
		String[] amPmArr = {"오전", "오후"};
		System.out.println(amPmArr[cal.get(Calendar.AM_PM)]);
		
		calFormat.append(amPmArr[cal.get(Calendar.AM_PM)]).append(" ")
		.append(cal.get(Calendar.DAY_OF_YEAR)).append(" ")
		.append(cal.get(Calendar.DAY_OF_WEEK)).append(
				"<<<")
		.append(cal.get(Calendar.HOUR)).append(" ")
		.append(cal.get(Calendar.HOUR_OF_DAY)).append(" ")
		.append(cal.get(Calendar.MINUTE)).append(" ")
		.append(cal.get(Calendar.SECOND)).append(" ")
		.append(cal.getActualMaximum(Calendar.DAY_OF_MONTH)).append("<<<<");
		
		//하나(여러번 안 쓰일 때) 뽑을 땐 calendar, 여러개 뽑을 때는 date 사용 권장
		
		//요일을 문자열로 출력하기
		String[] weekArray = {"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"};
		
		System.out.println(weekArray[(cal.get(Calendar.DAY_OF_WEEK )- 1)]);
		
		System.out.println(calFormat);
	}//UseCalendar
	
	public void useSet() {
		//1. 객체 생성 
		Calendar cal = Calendar.getInstance();
		
		System.out.println(cal);
		//2. method 호출
		//년만 변경: 2025 -> 2026
		cal.set(Calendar.YEAR, 2026);
		//월만 변경: 8 -> 6
		cal.set(Calendar.MONTH, 6-1);
		//일만 변경: 27 -> 1
		cal.set(Calendar.DAY_OF_MONTH, 1);
		
		//년-월-일 한 번에 변경
		cal.set(2026, 5, 1);
		
		StringBuilder calFormat = new StringBuilder();
		calFormat.append(cal.get(Calendar.YEAR)).append(" ")
		.append(cal.get(Calendar.MONTH) + 1).append(" ")
		.append(cal.get(Calendar.DAY_OF_MONTH)).append(" ")
		.append(",일,월,화,수,목,금,토".split(",")[cal.get(Calendar.DAY_OF_WEEK)]).append(" ")
		.append(cal.get(Calendar.DAY_OF_YEAR)).append(" ");
		
		System.out.println(calFormat);
	}//useSet
	
	public static void main(String[] args) {
		new UseCalendar().useSet();;
	}
}
