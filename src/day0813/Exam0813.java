package day0813;


/**
 * 아래의 일을 할 수 있는 instance method를 구현 후 호출해보세요<br>
 */
public class Exam0813 {
	public static final int SUN = 1;
	public static final int MON = 2;
	public static final int TUE = 3;
	public static final int WED = 4;
	public static final int THU = 5;
	public static final int FRI = 6;
	public static final int SAT = 7;
	
	/**
	 * 1. 자신의 이름을 콘솔에 출력하는 method 만들기<br>
	 */
	public static void name() {
		System.out.println("======문제 1======");
		System.out.println("내 이름은 박시연");
	}
	
	/**
	 * 2. 자신의 성(Last Name)을 반환하는 method 만들기<br>
	 * @return 성씨
	 */
	public static String lastName() {
		System.out.println("======문제 2======");
		return "박씨";
	}
	
	/**
	 * 3. 점수를 입력받아서 점수의 판정을 콘솔에 출력하는 method 만들기(Flow chart 그리기)<br>
	 * @param score 입력받은 점수
	 */
	public static void determScore(int score) {
		System.out.println("======문제 3======");
		
		if(-1 < score && score < 40) {
			System.out.println("과락");
		} else if(39 < score && score < 60) {
			System.out.println("다른 과목 참조");
		} else if(59 < score && score < 101){
			System.out.println("합격");
		} else {
			System.out.println("잘못된 점수");
		}
	}
	
	/**
	 * 4. 문자를 입력받아서 해당 문자가 대문자인지 소문자인지 숫자인지 판단하여 콘솔에 출력하는 일을 하는 method<br>
	 * @param value 대문자/소문자/숫자를 판별할 character
	 */
	public static void determCalOrd(char value) {
		System.out.println("======문제 4======");
		if(64 < (int)value && (int)value < 91) {
			System.out.println(value + "은(는) 대문자입니다");
		} else if(59 < (int)value && (int)value < 123) {
			System.out.println(value + "은(는) 소문자입니다");
		} else if(47 < (int)value && (int)value < 58) {
			System.out.println(value + "은(는) 숫자입니다");
		} else {
			System.out.println("잘못된 입력입니다");
		}
	}
	
	/**
	 * 5. 태어난 해를 입력받아서 나이를 반환하는 method<br>
	 * @param birthYear 태어난 해<br>
	 * @return 나이
	 */
	public static int returnAge(int birthYear) {
		System.out.println("======문제 5======");
		return (2025 - birthYear + 1);
	}
	
	/**
	 * 6. 정수로 월, 끝일, 1일의 요일의 숫자(일 - 1, 월 - 2, 화 - 3...)를 입력받아서 달력을 콘솔에 출력하는 일을 하는 method<br>
	 *   - 가변일<br>
	 *   printCalendar(8, 31, 6(1일이 금요일이므로 6 넣음))<br>
	 * @param month 월<br>
	 * @param lastDay 끝일<br>
	 * @param firstWeekDay 1일의 요일의 숫자
	 */
	public static void printCalendar(int month, int lastDay, int firstWeekDay) {
		System.out.println("======문제 6======");

		System.out.println("=====================" + month + "월달 달력======================");
		System.out.println("일\t월\t화\t수\t목\t금\t토");
		switch (firstWeekDay) {
		case SUN : break;
		case MON : System.out.print("\t"); break;
		case TUE : System.out.print("\t\t"); break;
		case WED : System.out.print("\t\t\t"); break;
		case THU : System.out.print("\t\t\t\t"); break;
		case FRI : System.out.print("\t\t\t\t\t"); break;
		case SAT : System.out.print("\t\t\t\t\t\t"); break;
		}
		
		for(int i = 1; i < lastDay + 1; i++) {
			if(firstWeekDay < 7) {
				System.out.print(i + "\t");
				firstWeekDay++;
			} else {
				System.out.println(i + "\t");
				firstWeekDay = 1;
			}
		}
	}
	
	public static void main(String[] args) {
		Exam0813 ex = new Exam0813();
		
		ex.name();
		System.out.println(ex.lastName());
		ex.determScore(0);
		ex.determCalOrd('G');
		System.out.println(ex.returnAge(2002));
		ex.printCalendar(7, 31, 3);
	}
}
