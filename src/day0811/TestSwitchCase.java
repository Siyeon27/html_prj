package day0811;

/**
 * switch~case: 일치하는 정수를 비교하기 위해서 만들어진 조건문<br>
 * 
 * 문법)<br>
 * 	switch( 정수를 저장한 변수명, 문자열 )<br>
 * 		case 상수 : 수행될 문장들...<br>
 * 		case 상수 : 수행될 문장들...<br>
 * 		.<br>
 * 		.<br>
 * 	default: 일치하는 상수가 없을 때 수행될 문장들...;<br>
 * 	}
 */
public class TestSwitchCase {
	public static final int ADD_EMP = 0;
	public static final int MODIFY_EMP = 1;
	public static final int SEARCH_EMP = 2;
	
	public static void main(String[] args) {
//		short i = 0;
//		
//		switch ( i ) {
//		case 32767: System.out.println("0");
//		case 1: System.out.println("1");
//		case 2: System.out.println("2");
//		default: System.out.println("해당 케이스 없음");
		
		//JDK1.7에서부터는 switch가 문자열을 비교할 수 있도록 기능이 추가됨
		String i = "자바";
		
		switch ( i ) {
		case "자바": System.out.println("0");
		case "C": System.out.println("1");
		case "Python": System.out.println("2");
		default: System.out.println("해당 케이스 없음");
		}
		
		//break를 사용한 switch~casw 빠져 나가기
		int ind = 0;
		switch( ind ) {
		case ADD_EMP: add();	break;
		case MODIFY_EMP: modify();	break;
		case SEARCH_EMP: search();	break;
		default: System.out.println("해당 case 없음");
		}
		
	}
	public static void add() {
		System.out.println("추가");
	}
	public static void modify() {
		System.out.println("변경");
	}
	public static void search() {
		System.out.println("검색");
	}

}
