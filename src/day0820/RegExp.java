package day0820;

/**
 * 정규식의 사용
 */
public class RegExp {
	public RegExp() {
		String msg = "hello! 자바 내 전화번호는 010-1234-5678이고, 내 나이는 25살, 우리집 번지는 20-1 번지";
		msg += "\n친구의 전화번호는 010-4321-8765 입니다.";
		System.out.println("원본 문자열: " + msg);
		
		System.out.println(msg.replaceAll("(\\d{3})-(\\d{4})-(\\d{4})", 
				"xxx-xxxx-xxxx"));
		//그룹 값의 사용 () - 그룹 => $그룹번호
		System.out.println(msg.replaceAll("(\\d{3})-(\\d{4})-(\\d{4})", 
				"$1-$2-$3"));
		
		System.out.println(msg.replaceAll("(\\d{3})-(\\d{1})(\\d{3})-(\\d{4})", 
				"$1-xxxx-$3"));

		System.out.println(msg.replaceAll("(\\d{3})-(\\d{4})-(\\d{1})(\\d{3})", 
				"$1-$2-x$4"));
		//긍정형 전방 탐색(패턴)(?=문자열)
		System.out.println(msg.replaceAll("(\\d{2})(?=살)","x"));
		//긍정형 후방 탐색(?<=문자열)(패턴)
		System.out.println(msg.replaceAll("(?<=나이는 )(\\d{2})","x"));
		//전방, 후방 탐색을 같이 사용하면 정교한 매칭이 가능해진다
		
		msg = "hello-HELLO-12e3456-자바 ㄱ 힣";
		System.out.println(msg);
		System.out.println(msg.replaceAll("[he]", "")); //각각의 글자에 패턴매칭
		System.out.println(msg.replaceAll("[a-z]", "")); //범위: 시작문자-끝문자
		System.out.println(msg.replaceAll("[A-Z]", "")); //범위: 시작문자-끝문자
		System.out.println(msg.replaceAll("[a-zA-Z0-9ㄱ-힣]", "")); //범위: 시작문자-끝문자
		
		msg = "안녕 29a 30b 오늘은 20일";
		System.out.println(msg);
		System.out.println(msg.replaceAll("(\\d{2,})(?=[a-z])", ""));
		
		msg = "안녕 hello 오늘은 hell 내일은 heloo";
		System.out.println(msg);
		System.out.println(msg.replaceAll("\\bhello\\b", "")); //단어의 경계
		
		msg = "hello 내 이메일은 test@sist.com입니다.";
		System.out.println(msg);
		System.out.println(msg.replaceAll("\\b[A-Za-z0-9%_+-]+@[A-"
				+ "Za-z0-1._]{2,}", "")); //@ 뒤에 2자 이상이면 날리겠다
		System.out.println(msg.replaceAll("\\b[A-Za-z0-9%_+-]+@[A-Za-z0-1._]{2,}\\b", "")); //@ 뒤에 2자 이상이면 날리겠다
		System.out.println(msg.replaceAll("\\b[A-Za-z0-9%_+-]+@[A-Za-z0-1._]{2,}", "")); //@ 뒤에 2자 이상이면 날리겠다
		
	}
	public static void main(String[] args) {
		new RegExp();
	}
}
