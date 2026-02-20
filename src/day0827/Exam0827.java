package day0827;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

/**
 * 1. 0, 1, 2, 3을 입력받는 method를 작성하고 문자열로 날짜형식을 반환하는 method 작성
 * 	반환되는 날짜 형식: "월-일-년 오전/오후 요일 시:분:초"의 형식을 가짐
 * 	입력값(0, 1, 2, 3)에 대해서: 0 = 한국의 날짜형태, 1 = 독일, 2 = 미국, 3 = 일본 이 반환되어야 한다
 * 	입력값이 0, 1, 2, 3이 아니면: 한국의 날짜 형식으로 반환한다
 * 	method를 호출하여 날짜를 출력
 * 2. 파일명을 매개변수로 받는 method를 만들고 입력된 파일명에 백업파일명을 반환하는 일을 하는 method 작성
 * 	백업파일명: "Abc.java"가 argument로 입력되면 반환되는 백업파일명은 "Abc_bak.java"의 형식을 return 되어야한다
 */
public class Exam0827 {
	public Exam0827() {}
	
	public String returnDate(int idx) {
		String result = "";
		StringBuilder inputDate = new StringBuilder();
		LocalDateTime localDate = LocalDateTime.now();
		
		switch (idx) {
		case 1: { 
			DateTimeFormatter date = DateTimeFormatter.ofPattern("MM-dd-yyyy a EEEE hh:mm:ss ", Locale.GERMAN);
			inputDate.append(localDate.format(date));
			break;
		}
		case 2:{
			DateTimeFormatter date = DateTimeFormatter.ofPattern("MM-dd-yyyy a EEEE hh:mm:ss ", Locale.US);
			inputDate.append(localDate.format(date));
			break;
		}
		case 3: {
			DateTimeFormatter date = DateTimeFormatter.ofPattern("MM-dd-yyyy a EEEE hh:mm:ss ", Locale.JAPAN);
			inputDate.append(localDate.format(date));
			break;
		}
		default:
			DateTimeFormatter date = DateTimeFormatter.ofPattern("MM-dd-yyyy a EEEE hh:mm:ss ", Locale.KOREA);
			inputDate.append(localDate.format(date));
			break;
		}
		
		result = inputDate.toString();
		return result;
		
	}
	
	public void printDate(String date) {
		System.out.println(date);
	}
	
	public String createBackUp(String fileName) {
		String result = "";
		
		String[] splitFileName = fileName.split("[.]");
		result = splitFileName[0] + "_bak." + splitFileName[1];
		
		return result;
	}
	
	public static void main(String[] args) {
		Exam0827 ex = new Exam0827();
		
		ex.printDate(ex.returnDate(1));
		System.out.println(ex.createBackUp("Hello.java"));
	}
}
