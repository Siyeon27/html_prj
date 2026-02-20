package day1002;

import java.util.Random;

/**
 * 업무를 구현하는 클래스
 */
public class Work {
	
	/**
	 * 0~11 사이의 수 중 하나를 난수로 발생
	 * @return 발생된 난수
	 */
	public int randomNumber() {
		int randomNum = 0;
		
		randomNum = new Random().nextInt(11); //0~10 사이의 난수 발생
		
		return randomNum;
	}//randomNumber
	
	/**
	 * 입력된 글자에서 10글자만 잘라내 반환하는 일
	 * @param msg
	 * @return
	 */
	public String sub(String msg) throws Exception{
		String temp = null;
		
		try {
			temp = msg.substring(0, 10);
		} catch(IndexOutOfBoundsException iobe) {
			throw new Exception("10글자 이내의 문자열은 자를 수 없습니다.");
		}//end catch
		
		return temp;
	}
}//class
