package day0819;

import kr.co.sist.util.Zodiac;

/**
 * 아래의 작업을 instance method로 만들어서 사용하는 class를 작성하고, 작업을 사용하는 클래스를 만들고(2개여아 함)
 * 객체화하여 method를 호출하는 코드를 구현하여라(Class Diagram도 그리기)
 * 
 * 	주민번호의 형식 oooooo - ooooooo
 * 		1. 주민번호를 입력받아 instance variable에 저장하는 생성자, Getter, Setter를 생성
 * 		2. 인스턴스 변수에 저장된 주민번호의 글자 수가 (대시포함) 14자리인지 체크하여 boolean으로 반환하는 일을 하는 
 * 			method 작성(14자리 true / false)
 * 		3. 인스턴스 변수에 저장된 주민번호의 6번째 인덱스 문자가 '-'인지를 체크하여 boolean으로 반환하는 일을 하는
 * 			method 작성(해당 자리에 '-' true / false
 * 		4. 인스턴스 자리에 저장된 주민번호에서 생년월일을 연상하여 문자열로 반환하는 일을 하는 method 작성
 * 				1, 2, 5, 6 - 1900
 * 				3, 4, 7, 8 - 2000
 * 				9, 0 - 1800
 * 		5. 인스턴스 변수에 저장된 주민번호에서 나이를 구하여 정수로 반환하는 일 method 작성
 * 		6. 인스턴스 변수에 저장된 주민번호에서 성별을 구하여 문자열로 반환하는 일 method 작성
 * 		7. 인스턴스 변수에 저장된 주민번호에서 외국인인지 내국인인지를 구하여 문자열로 반환하는 일 method 작성
 * 			0, 1, 2, 3, 4, 9: 내국인, 5, 6, 7, 8: 외국인
 * 		8. 인스턴스 변수에 저장된 주민번호에서 띠를 구하여 문자열로 반환하는 일 method 작성
 */
public class Exam0819 {
	private String residentNum;
	
	public Exam0819(){
		
	}
	
	public Exam0819(String residentNum) {
		this.residentNum = residentNum;
	}
	
	public String getResidentNum() {
		return residentNum;
	}
	public void setResidentNum(String residentNum) {
		this.residentNum = residentNum;
	}
	
	public boolean checkLetter(String inputRN) {
		if(inputRN.length() == 14) {
			return true;
		}
		
		return false;
	}
	
	public boolean checkDash(String inputRN) {
		if(inputRN.indexOf("-") != -1) {
			return true;
		}
		
		return false;
	}
	
	public String returnBirth(String inputRN) {
		String firstRN = inputRN.substring(0, inputRN.indexOf("-"));
		String lastRN = inputRN.substring(inputRN.indexOf("-") + 1);
		
		if(lastRN.startsWith("1") || lastRN.startsWith("2") || lastRN.startsWith("5") || lastRN.startsWith("6")) {
			firstRN = 19 + firstRN;
		} else if(lastRN.startsWith("3") || lastRN.startsWith("4") || lastRN.startsWith("7") || lastRN.startsWith("8")) {
			firstRN = 20 + firstRN;
		} else {
			firstRN = 18 + firstRN;
		}
		
		return firstRN.substring(0, 4) + "년 " + firstRN.substring(4, 6) + "월 " + firstRN.subSequence(6, 8) + "일";
	}
	
	public int calculateAge(String inputRN) {
		String firstRN = inputRN.substring(0, inputRN.indexOf("-"));
		String lastRN = inputRN.substring(inputRN.indexOf("-") + 1);
		
		if(lastRN.startsWith("1") || lastRN.startsWith("2") || lastRN.startsWith("5") || lastRN.startsWith("6")) {
			firstRN = "19" + firstRN.substring(0, 2);
		} else if(lastRN.startsWith("3") || lastRN.startsWith("4") || lastRN.startsWith("7") || lastRN.startsWith("8")) {
			firstRN = "20" + firstRN.substring(0, 2);
		} else {
			firstRN = "18" + firstRN.substring(0, 2);
		}
		
		System.out.println(firstRN);
		
		return (2025 - Integer.parseInt(firstRN) + 1);
	}
	
	public String checkGender(String inputRN) {
		String lastRN = inputRN.substring(inputRN.indexOf("-") + 1);
		
		return (lastRN.indexOf(0) % 2 == 0) ? "여성" : "남성";
	}
	
	public String checkForeigner(String inputRN) {
		String lastRN = inputRN.substring(inputRN.indexOf("-") + 1);
		
		if (lastRN.substring(0, 1).equals("5") ||lastRN.substring(0, 1).equals("6") || lastRN.substring(0, 1).equals("7") || lastRN.substring(0, 1).equals("8"))
			return "외국인";
		else
			return "내국인";
	}
	
	public String checkZodiac(String inputRN) {
		String firstRN = inputRN.substring(0, inputRN.indexOf("-"));
		
		int zodiacFlag = firstRN.indexOf(0, 3) % 12;
		
		switch ( zodiacFlag) {
		case Zodiac.MONKEY : return "원숭이";
		case Zodiac.CHICKEN: return "닭";
		case Zodiac.DOG: return "개";
		case Zodiac.PIG: return "돼지";
		case Zodiac.MOUSE: return "쥐";
		case Zodiac.COW: return "소";
		case Zodiac.TIGER: return "호랑이";
		case Zodiac.RABBIT: return "토끼";
		case Zodiac.DRAGON: return "용";
		case Zodiac.SNAKE: return "뱀";
		case Zodiac.HORSE: return "말";
		default: return "양"; 
		}
	}
}
