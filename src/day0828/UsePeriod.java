package day0828;

import java.time.LocalDate;
import java.time.Period;

public class UsePeriod {
	public UsePeriod() {
		//날짜 객체 얻기
		LocalDate ld = LocalDate.now();
		LocalDate ld2 = LocalDate.now();
		
		ld2 = ld2.plusYears(1);
		ld2 = ld2.plusMonths(1);
		ld2 = ld2.plusDays(3); //연산 현재월에 없는 날이 입력되면 다음 월에 반영
		
		System.out.println("ld : " + ld);
		System.out.println("ld2 : " + ld2);
		
		//2. 날짜 객체를 연산할 수 있는 has a 관계를 설정하여 객체 얻기
		Period p = Period.between(ld, ld2);
		System.out.println("년도 차: " + p.getYears());
		System.out.println("월 차: " + p.getMonths());
		System.out.println("일 차: " + p.getDays());
	}//UsePeriod
	
	public static void main(String[] args) {
		new UsePeriod();
	}//main
}//class
