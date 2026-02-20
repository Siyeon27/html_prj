package test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import kr.co.sist.pstmt.dao.PstmtMemberDAO;
import kr.co.sist.pstmt.service.PstmtMemberService;
import kr.co.sist.statement.dto.MemberDTO;

import org.junit.jupiter.api.DisplayName;

class PstmtTest {
	@Disabled
	@DisplayName("DAO회원정보 추가 테스트")
	@Test
	void testDAO() {
		PstmtMemberDAO pmDAO = PstmtMemberDAO.getInstance();
		
		MemberDTO mDTO = new MemberDTO(5, 5, "민병조", "남성", "010-1111-2222", null);
		
		try {
			assertEquals(pmDAO.insertMember(mDTO), 1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Disabled
	@DisplayName("DAO회원정보 추가 테스트")
	@Test
	void testService() {
		PstmtMemberService pms = new PstmtMemberService();
		MemberDTO mDTO = new MemberDTO(5, 5, "민병조", "남성", "010-1111-2222", null);
		
		assertTrue(pms.addMember(mDTO));
	}
	
	@Disabled
	@DisplayName("Service 회원정보 전체 조회 테스트")
	@Test
	void testSelectAllMember() {
		PstmtMemberService pms = new PstmtMemberService();
		
		assertEquals(pms.searchAllMember().size(), 4);
		
		//DAO를 사용해 테스트
//		assertThrows(Exception.class, ()->pms.searchAllMember()); 
//		assertDoesNotThrow(()->pms.searchAllMember()); //예외가 발생하지 않으면 테스트 성공
		
	}
	
	@DisplayName("Service 회원정보 번호 조회 테스트")
	@Test
	void testSelectOneMember() {
		PstmtMemberService pms = new PstmtMemberService();
		
		assertNotNull(pms.searchOneMember(100));
		
		//DAO를 사용해 테스트
//		assertThrows(Exception.class, ()->pms.searchAllMember()); 
//		assertDoesNotThrow(()->pms.searchAllMember()); //예외가 발생하지 않으면 테스트 성공
		
	}
}