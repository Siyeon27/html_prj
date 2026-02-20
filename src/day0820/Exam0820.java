package day0820;

/**
 * 1. "test@test.com,kim@sist.co.kr,lee12@naver.com,parktest.com,kim123@com,test1234@gmail.com"
 * 	CSV 데이터를 배열로 만들고 2번 method에 배열 값을 넣어서 반환되는 메시지를 콘솔에 출력하세요
 * 2. 이메일의 유효성 검증하여 결과를 문자열로 반환하는 method 작성
 * 	유효성:
 * 		글자수가 5자 이하면 - 메일의 글자수가 충분하지 못합니다
 * 		@이 없으면 - 메일에 @이 없습니다
 * 		.이 없으면 - 메일에 .이 없습니다
 * 		@과 .의 순서가 바뀌었다면 - @ . 의 순서가 바뀌었다
 * 		모든 유효성을 만족하면 "유효한 메일"을 반환
 * 3. 1번 메일 주소에서 유효한 메일 주소의 개수를 출력 (4개여야해)
 * 4. 유효한 메일 중에 gTLD의 개수 출력 (com 개수 출력)
 */
public class Exam0820 {
	public Exam0820 () { }
	
	public void inputArray(String input) {
		System.out.println("------문제 1------");
		
		String[] mailArray = input.split(",");
		
		for(String temp : validateArray(mailArray)) {
			System.out.println(temp);
		}
		
		countMail(mailArray);
		printGTLD(mailArray);
	}
	
	public String[] validateArray(String[] inputArray) {
		System.out.println("------문제 2------");
		
		String[] result = new String[inputArray.length];
		for(int i = 0; i < inputArray.length; i++) {
			if(inputArray[i].length() > 5) {
				if(inputArray[i].indexOf("@") != -1) {
					if(inputArray[i].indexOf(".") != -1) {
						if(inputArray[i].indexOf("@") < inputArray[i].indexOf(".")) {
							result[i] = "유효한 메일";
						} else {
							result[i] = "@, .의 순서가 바뀌었습니다";
						}
					} else {
						result[i] = "메일에 .이 없습니다";
					}
				} else {
					result[i] = "메일에 @이 없습니다";
				}
			} else {
				result[i] = "메일의 글자수가 충분하지 못합니다";
			}
		}
		
		return result;
	}
	
	public void countMail(String[] inputArray) {
		System.out.println("------문제 3------");
		
		int cnt = 0;
		
		for(int i = 0; i < inputArray.length; i++) {
			if(inputArray[i].length() > 5) {
				if(inputArray[i].indexOf("@") != -1) {
					if(inputArray[i].indexOf(".") != -1) {
						if(inputArray[i].indexOf("@") < inputArray[i].indexOf(".")) {
							cnt++;
						} else {}
					} else {}
				} else {}
			} else {}
		}
		
		System.out.printf("유효한 메일의 개수: %s\n", cnt);
	}
	
	public void printGTLD(String[] inputArray) {
		System.out.println("------문제 4------");
		
		int count = 0;
		
		for(String temp : inputArray) {
			if(temp.replaceAll("[A-Za-z0-9%_+-]{2,}[.]", "").equals("com")) {
				count++;
			} else if(temp.replaceAll("[A-Za-z0-9%_+-]{2,}@[A-Za-z0-9%_+-]{2,}[.]", "").equals("com")) {
				count++;
			} else if(temp.replaceAll("[A-Za-z0-9%_+-]{2,}@", "").equals("com")) {
				count++;
			}
			
//			if(temp.endsWith("com")) {
//				count++;
		}
		
		System.out.println(count);
	}
	
	public static void main(String[] args) {
		Exam0820 ex = new Exam0820();
		String input = "test@test.com,kim@sist.co.kr,lee12@naver.com,parktest.com,kim123@com,test1234@gmail.com";
		
		ex.inputArray(input);
	}
}
