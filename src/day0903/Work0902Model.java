package day0903;

import static java.lang.Integer.parseInt;

import java.util.Calendar;

public class Work0902Model {
	public String[][] createCalendar(String year, String month) {
		String[][] calArr = null;
		Calendar cal = Calendar.getInstance(); // 2025.08.29를 가짐
		
		//문자열이 존재하는지를 비교
		//문자열을 먼저 두고 year과 같은 변수를 뒤에 두면 NullPointException이 발생하지 않음
		if( year == null || "".equals(year) ) {//year 객체가 생성되어있지 인하고 ""면 현재 년도 설정
			year = String.valueOf(cal.get(Calendar.YEAR));
		} //end if
	
		if( month == null || "".equals(month) ) {//month 객체가 생성되어있지 인하고 ""면 현재 년도 설정
			month = String.valueOf(cal.get(Calendar.MONTH) + 1);
		} //end if
		
		cal.set(Calendar.YEAR, parseInt(year)); //입력 되엇거나 초기화된 년도 달력객체 재설정
		cal.set(Calendar.MONTH, parseInt(month) - 1); //입력 되었거나 초기화된 월로 달력객체 재설정
		
		//1일을 출력하기 전 공백 형성 => 1일의 요일 수 (Calendar.DAY_OF_WEEK)
		cal.set(Calendar.DAY_OF_MONTH, 1);
		
		//Calendar 클래스를 사용한 월에 주차(주 수)를 얻을 수 있다
		int weekCnt = cal.getActualMaximum(Calendar.WEEK_OF_MONTH);
		calArr = new String[weekCnt][Calendar.SATURDAY];
		
//		System.out.println(calArr.length + " / " + calArr[0].length);

		weekCnt = 0;
		int dayCnt = 0;
		int startDayOfWeek = cal.get(Calendar.DAY_OF_WEEK); //시작일의 요일
		
		//시작일의 요일을 출력하기 전 공백을 설정
		for(int i = 1; i < startDayOfWeek; i++) {
			calArr[weekCnt][dayCnt++] = "";
		}//end for
		
		//요일 추가: 끝 일을 알 수가 없다
		for(int tempDay = 1; tempDay < 33; tempDay++) {
			//설정된 요일이 현재 월에 없으면 Calendar 객체는 자동으로 다음달 1일로 설정하게 됨
			cal.set(Calendar.DAY_OF_MONTH, tempDay); //임시 증가하는 일을 달력 객체에 설정
			
			if(tempDay != cal.get(Calendar.DAY_OF_MONTH)) {
				//임시 증가 일자와 달력에 설정된 달짜가 다르면 현재월의 종료일
				for(int blank = cal.get(Calendar.DAY_OF_WEEK); blank < Calendar.SATURDAY + 1; blank++) {
					calArr[weekCnt][dayCnt++] = "";
				}
				break;
			} //end if
			
			//날짜를 추가
			calArr[weekCnt][dayCnt++] = String.valueOf(tempDay);
			//설정된 날짜가 토요일이면 줄 변경
			//if로 처리하는 것 보다 switch로 처리하는게 더 빠름
			switch(cal.get(Calendar.DAY_OF_WEEK)) {
			case Calendar.SATURDAY: 
				weekCnt++; //행 증가
				dayCnt = 0; //0열
			} //end switch
		}//end for
		
		return calArr;
	}
}
