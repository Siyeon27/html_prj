package day0827;

import java.rmi.registry.LocateRegistry;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * SimpleDateFormat, Date 클래스를 사용
 */
public class UseSimpleDateFormat {
	public UseSimpleDateFormat() {
		//1. 객체 생성
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd a H, k / K, h : mm : ss EEE");
		SimpleDateFormat sdf2 =
				new SimpleDateFormat("yyyy-MM-dd a H, k / K, h : mm : ss EEEE", Locale.UK);
		
		//2. method를 호출
		System.out.println(sdf.format(date));
		System.out.println(sdf2.format(date));
	}//UseSimpleDateFormat
	public static void main(String[] args) {
		new UseSimpleDateFormat();
	}//main
}//class
