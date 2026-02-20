package kr.co.sist.statement.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import kr.co.sist.statement.dto.MemberDTO;

/**
 * DAO(Data Access Object): DBMS에 대한 작업만 정의
 * method 명엔 SQL문을 넣어 정의함
 */
public class MemberDAO {
	/**
	 * 회원 정보를 member table에 추가하는 일
	 * @param mDTO 추가할 회원 정보
	 */
	public void insertMember(MemberDTO mDTO) throws SQLException {
		//1.드라이버 로딩
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//end catch
		//2.로딩된 드라이버를 사용하여 커넥션 얻기
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "scott";
		String pass = "tiger";
		
		Connection con = null;
		Statement stmt = null;
		
		try {
			con = DriverManager.getConnection(url, id, pass);
			//3.쿼리문 생성 객체 얻기
			stmt = con.createStatement();
//			String insertMember =
//			"insert into member(num, name, age, gender, tel) values(seq_member.nextval, '"
//			 + mDTO.getName() + "', " + mDTO.getAge() + ", '" + mDTO.getGender() + "', '"
//			 + mDTO.getTel() + "')";
			
			StringBuilder insertMember = new StringBuilder();
			insertMember.append("insert into member(num, name, age, gender, tel) values(seq_member.nextval, '")
			.append(mDTO.getName()).append("', ").append(mDTO.getAge()).append(", '").append(mDTO.getGender())
			.append("', '").append(mDTO.getTel()).append("')");

			//4.쿼리문 구행 후 결과 얻기
			stmt.executeUpdate(insertMember.toString());
			
			//5.연결끊기
		} finally {
			if(stmt!=null) { stmt.close(); }
			if(con !=null) { con.close(); }
		}
	}//insertMember
	
	/**
	 * 회원 정보를 변경하는 일
	 * @param mDTO
	 * @return 0: 회원 번호 없음, 1: 입력받은 회원으로 변경
	 * @throws SQLException DBMS와 문제 발생
	 */
	public int updateMember(MemberDTO mDTO) throws SQLException {
		int flag = 0;
		//1.드라이버 로딩
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}//end catch
		//2.로딩된 드라이버를 사용하여 커넥션 얻기
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "scott";
		String pass = "tiger";
				
		Connection con = null;
		Statement stmt = null;
				
		try {
			con = DriverManager.getConnection(url, id, pass);
			//3.쿼리문 생성 객체 얻기
			stmt = con.createStatement();
			
			//회원 번호를 조건으로 사용하여 나이, 전화번호를 변경
			StringBuilder updateMember = new StringBuilder();
			updateMember
			.append("	update member	")
			.append("	set	age=	").append(mDTO.getAge())
			.append(",tel='").append(mDTO.getTel()).append("'")
			.append("	where num=	").append(mDTO.getNum());
			
			//4.쿼리문 구행 후 결과 얻기
			flag = stmt.executeUpdate(updateMember.toString()); //변경한 행의 수
			
			//5.연결끊기
		} finally {
			if(stmt!=null) { stmt.close(); }
			if(con !=null) { con.close(); }
		}
		
		return flag;
	}//updateMember
	
	/**
	 * 회원 정보를 삭제하는 일
	 * @param memberNum 삭제할 회원번호
	 * @return 0: 회원 번호 없음, 1: 회원번호로 삭제
	 * @throws SQLException DBMS와 문제 발생
	 */
	public int deleteMember(int memberNum) throws SQLException {
		int flag = 0;
		
		//1.드라이버 로딩
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}//end catch
		//2.로딩된 드라이버를 사용하여 커넥션 얻기
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "scott";
		String pass = "tiger";
						
		Connection con = null;
		Statement stmt = null;
						
		try {
			con = DriverManager.getConnection(url, id, pass);
			//3.쿼리문 생성 객체 얻기
			stmt = con.createStatement();
					
			//회원 번호를 조건으로 사용하여 레코드를 삭제
			StringBuilder deleteMember = new StringBuilder();
			deleteMember
			.append("	delete from member	")
			.append("	where num=	").append(memberNum);
					
			//4.쿼리문 구행 후 결과 얻기
			flag = stmt.executeUpdate(deleteMember.toString()); //변경한 행의 수
			//5.연결끊기
		} finally {
			if(stmt!=null) { stmt.close(); }
			if(con !=null) { con.close(); }
			}
		return flag;
	}//deleteMember
	
	/**
	 * 모든 회원 정보를 검색
	 * @return 모든 회원
	 * @throws SQLException DBMS와 문제 발생
	 */
	public List<MemberDTO> selectAllMember() throws SQLException {
		List<MemberDTO> list = new ArrayList<MemberDTO>();
		
		//1. 드라이버 로딩
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		//2. 커넥션 얻기
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "scott";
		String pass = "tiger";
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(url, id, pass);
			//3. 쿼리믄 셍상 겍체 얻기
			stmt = con.createStatement();
			//4. 쿼리문 수행 후 결과 얻기 (cursor의 제어권을 얻기
			String selectMember = "select num, name, age, gender, tel, input_date from member order by num";
			//조회 결과를 움직일 수 있는 cursor의 제어권을 받음
			rs = stmt.executeQuery(selectMember);
			int num = 0; //회원 번호
			String name = ""; //회원 명
			int age = 0; //회원 나이
			String gender = ""; //성별
			String tel = ""; //전화번호
			Date input_date = null;
			
			MemberDTO mDTO = null;
			
			while(rs.next()) {//조회 결과에 다음 레코드가 존재하는지
				num = rs.getInt("num");
				name = rs.getString("name");
				age = rs.getInt("age");
				gender = rs.getString("gender").trim();
				tel = rs.getString("tel");
				input_date = rs.getDate("input_date");
				
				//조회 결과 없을 하나로 묶어서 관리하기 위해 DTO(VO) 설정
				mDTO = new MemberDTO(num, age, name, gender, tel, input_date);
				//같은 이름의 객체가 사라지지 않게 list에 추가
				list.add(mDTO);
			}
			
		}finally {
			//연결 끊기
			if(rs != null) { rs.close(); }
			if(stmt != null) { stmt.close(); }
			if(con != null) { con.close(); }
		}
		return list;
	}
	
	public MemberDTO selectOneMember(int memberNum) throws SQLException {
		MemberDTO member = null;
		
		//1. 드라이버 로딩
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//2. 커넥션 얻기
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "scott";
		String pass = "tiger";
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			con = DriverManager.getConnection(url, id, pass);
			//3. 쿼리문 생성객체 얻기
			stmt = con.createStatement();
			//4. 쿼리문 수행 후 결과 얻기
			StringBuilder selectOneMember = new StringBuilder();
			selectOneMember
			.append("	SELECT NUM, NAME, AGE, GENDER, TEL, INPUT_DATE	")
			.append("	FROM MEMBER	")
			.append("	WHERE NUM = 	").append(memberNum);
			
			rs = stmt.executeQuery(selectOneMember.toString());
			
			if(rs.next()) {//쿼리로 인한 조회 결과가 존재한다면
				member = new MemberDTO();
				member.setNum(memberNum);
				member.setName(rs.getString("name"));
				member.setAge(rs.getInt("age"));
				member.setGender(rs.getString("gender").trim());
				member.setTel(rs.getString("tel"));
				member.setInput_date(rs.getDate("input_date"));
			}
			
		} finally {
			//5. 연결 끊기
			if(rs != null) { rs.close(); }
			if(stmt != null) { stmt.close(); }
			if(con != null) { con.close(); }
		}
		
		return member;
	}
	
	public static void main(String[] args) {
		MemberDAO mDAO = new MemberDAO();
		MemberDTO mDTO = new MemberDTO(1, 30, "남지우오라클마스터", "남자", "111-1111-1111", null);
		try {
			mDAO.deleteMember(7);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
}//class
