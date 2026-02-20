package day0814;

/**
 * 
 */
public class UseEscapeCharacter {
	public static void main(String[] args) {
		//콘솔에 안녕하세요 출력
		System.out.println("안녕하세요");
		//콘솔에 '안녕하세요' 출력
		System.out.println("'안녕하세요'");
		//콘솔에 "안녕하세요" 출력
		System.out.println('"' + "안녕하세요" + '"');
		System.out.println("\"안녕하세요\""); // \뒤에 나오는 한 자는 일반문자가 아니라 특수문자로 취급되므로 그대로 출력됨
		System.out.println("c:\\dev\\env.bat");
		
		System.out.println("안녕\n하세요?");
		System.out.println("안녕\r하세요?");
		
		System.out.println("오늘은\t목요일\t입니다");
	}
}