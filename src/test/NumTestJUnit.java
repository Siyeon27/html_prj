package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import day1002.Work;

class NumTestJUnit {
	@DisplayName("난수 발생 테스트 케이스")
	@Test
	void test() {
//		fail("Not yet implemented");
		//테스트 코드 작성
		Work work = new Work();
		
		int num = work.randomNumber();
		
		System.out.println(num);
		
		//JUnit네서 제공하는 단정 method 사용
//		assertEquals(num, 0); //0이면 성공, 0이 아니면 실패
		assertNotEquals(num, 0); //0이 아니면 성공, 0이면 실패
	}
	
	@DisplayName("예외처리 테스트")
	@Test
	void test2() {
		//테스트 코드 작성
		Work work = new Work();
		//문자열이 10글자 이내라면 예외가 발생하게 된다
		String msg = "너의손을붙잡고천천히다가와주던너의모습을기억해";
		String msg2 = "아삘댓";
		//예외가 발생하지 않았을 때 테스트 성공
		assertDoesNotThrow(()->work.sub(msg));
		//예외가 발생했을 때 테스트 성공
		assertThrows(Exception.class, ()->work.sub(msg2));
	}

}
