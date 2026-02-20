package day0819;

/**
 * 문자열의 시작주소를 저장할 수 있는 데이터 형인 java.lang.String 클래스를 사용<br>
 * 문자열은 문자열 저장소(String literal)에 유일하게 저장된다
 */
public class UseString {
	
	public void UseString() {
		//기본형 형식 사용 String str = "abc"
		String str = "abc";
		//참조형 형식 사용 String str = new String("문자열")
		String str2 = new String("abc");
		
		// 관계연산자 ==을 사용하여 비교하면 기본형과 참조형이 다른 결과가 나온다
		System.out.println("기본형 형식 " + str + " / " + (str == "abc"));
		System.out.println("참조형 형식 " + str2 + " / " + (str2 == "abc"));
		
		// equals method를 사용하면 기본형, 참조형 같은 결과가 나온다
		System.out.println("기본형 형식 " + str + " / " + (str.equals("abc")));
		System.out.println("참조형 형식 " + str2 + " / " + (str2.equals("abc")));
		
		String temp = "abcDeFg";
		String email = new String("julie020219@gmail.com");
		
		System.out.println(temp + "의 글자수: " + temp.length());
		System.out.println("\"안녕 하세요?\"의 글자수: " + "안녕 하세요?".length());
		
		System.out.println(temp + "를 모두 대문자로: " + temp.toUpperCase());
		
		System.out.println(temp + "를 모두 소문자로: " + temp.toLowerCase());
		
		System.out.println(temp + "에서 3번째 인덱스에 해당하는 문자: " + temp.charAt(3));
		
		System.out.println(temp + "에서 \"e\"에 해당하는 인덱스: " + temp.indexOf("e"));
		System.out.println(temp + "에서 \"e\"에 해당하는 인덱스: " + temp.indexOf("DeF"));
		// 문자열이 없다면 -1 반환
		
		temp = "java oracle";
		System.out.println(temp + "에서 뒤에서부터 \"a\"에 해당하는 인덱스 " + 
		temp.lastIndexOf("a"));
		
		//가장 마지막 문자에 끝 문자가 덮어써진다. 끝 인덱스 + 1
		temp = "반장 박상현님!";
		System.out.println(temp + "에서 3~5번째 인덱스에 해당하는 하위 문자열: " + temp.substring(3, 6));
		
		System.out.println(email.substring(0, 11));
		System.out.println(email.substring(12));
		
		temp = "";
		System.out.println(temp.isEmpty());
		
//		temp = null;
//		System.out.println(temp.isEmpty());
		
		temp = "   A BC   ";
		System.out.println(temp.trim());
		
		temp = "abc";
		System.out.println(temp + "가 \"abc\"와 같니? [" + temp.equals("abc") + "]");
		
		temp = "   Java Oracle   ";
		System.out.println("[" + temp + "]에서 모든 공백 제거: " + temp.replaceAll(" ", ""));
		
		temp = "오늘은";
		String temp2 = "화요일입니다";
		
		String temp3 = temp.concat(temp2);
		System.out.println(temp3);
		
		int year = 2025;
		int month = 8;
		int day = 19;
		
		String name = "신용권";
		double height = 171.1;
		String msg = String.format("오늘은 %d년 %d월 %d일입니다.내 이름은 %s 입니다. 키는 %.1f",
				year, month, day, name, height);
		System.out.println(msg);
	}
	
	/**
	 * 입력되는 email의 유효성 검증을 수행하고 유효하면 true 반환, 무효하면 false 반환하는
	 * 일을 코드로 작성<br>
	 * 	유효성: 이메일의 길이는 "5"자 이상이어야하고 이메일 "@", "."이 포함되어있어야 한다
	 * 	"@"이 먼저 나와야 하고, "."은 나중에 나와야 한다. 만족시 true, 불만족시 false 반환
	 * @param email 유효성 검증할 메일
	 * @return 결과
	 */
	public boolean validateEmail(String email) {
//		if(email.length() > 5) {
//			if(email.contains("@") && email.contains(".")) {
//				if(email.indexOf("@") < email.indexOf(".")) {
//					return true;
//				}
//			}
//		}
		
		boolean flag = false;
		int at = email.indexOf("@");
		int dot = email.indexOf(".");
		
		flag = email.length() > 5 && at != -1 && dot != -1 && at < dot;
		
		return flag;
//		return false;
	}
	
	public static void main(String[] args) {
		UseString us = new UseString();
		us.UseString();
		
//		new UseString().UseString(); //객체화 후 method 하나 호출
		
		
		String temp = "test@test.com";
		String temp2 = "testtest.com";
		String temp3 = "test@testcom";
		String temp4 = "a@b.c";
		String temp5 = "test.test@com";
		
		// validateEmail 호출하여 위의 이메일로 테스트 수행
		
		System.out.println(us.validateEmail(temp)?"유효":"무효");
		System.out.println(us.validateEmail(temp2));
		System.out.println(us.validateEmail(temp3));
		System.out.println(us.validateEmail(temp4));
		System.out.println(us.validateEmail(temp5));
	}
}
