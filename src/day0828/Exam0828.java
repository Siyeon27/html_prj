package day0828;

import java.util.Calendar;

/**
 * 1. 원하는 년도(String)와 월(String)을 매개변수로 입력받아 해당 년, 월의 달력을 String 으로 반환하는 method 작성
 * 	Calendar 클래스를 사용하여 입력된 년 월에 해당하는 달력을  StringBuilder에 저장하고 반환함
 * 	만약 년이나 월이 입력되지 않은 경우에는 현재 년과 월로 달력을 생성한다
 * 	위의 method를 호출하여 반환되는 달력의 문자열을 받아 콘솔에 출력하는 method 작성
 * 		ex) 일 월 화 수 목 금 토
 * 						1 2
 * 			3 4 5  6 7  8 9
 * 		DAY_OF_WEEK, DAY_OF_MONTH, get, set
 */
public class Exam0828 {
	public Exam0828() { }//Exam0828
	
	public String returnCalendar(String year, String month) {
		Calendar useCal = Calendar.getInstance();
		StringBuilder calendar = new StringBuilder();
		
		
		if(year != null && month != null && !year.isEmpty() && !month.isEmpty()) {
			useCal.set(Calendar.YEAR, Integer.parseInt(year));
			useCal.set(Calendar.MONTH, (Integer.parseInt(month)) - 1);
		} //end if
		
		useCal.set(Calendar.DATE, 1);
		
		calendar.append("===================" + useCal.get(Calendar.YEAR) + "년 " + (useCal.get(Calendar.MONTH) + 1) +
				"월 달력===================\n")
		.append("일\t월\t화\t수\t목\t금\t토\n");
		
		switch (useCal.get(Calendar.DAY_OF_WEEK)) {
		case Calendar.MONDAY: calendar.append("\t"); break;
		case Calendar.TUESDAY: calendar.append("\t\t"); break;
		case Calendar.WEDNESDAY: calendar.append("\t\t\t"); break;
		case Calendar.THURSDAY: calendar.append("\t\t\t\t"); break;
		case Calendar.FRIDAY: calendar.append("\t\t\t\t\t"); break;
		case Calendar.SATURDAY: calendar.append("\t\t\t\t\t\t"); break;
		}
		
		for(int i = 0; i < useCal.getActualMaximum(Calendar.DAY_OF_MONTH); i++) {
			calendar.append((i + 1) + "\t");
			useCal.set(Calendar.DATE, i + 1);
			
			if(useCal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
				calendar.append("\n");
			}
		}
		
		return calendar.toString();
	}//returnCalendar
	
	public void printCalendar() {
		Exam0828 ex = new Exam0828();
		
		String year = "2025";
		String month = "8";
		
		System.out.println(ex.returnCalendar(year, month));
	}//printCalendar
	
	public static void main(String[] args) {
		Exam0828 ex = new Exam0828();
		
		ex.printCalendar();
	}
	
}//class
