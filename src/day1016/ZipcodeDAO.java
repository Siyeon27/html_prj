package day1016;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import kr.co.sist.pstmt.dao.GetConnection;

public class ZipcodeDAO {
	private static ZipcodeDAO zDAO;
	
	private ZipcodeDAO() {
	}
	
	public static ZipcodeDAO getInstance() {
		if(zDAO == null) {
			zDAO = new ZipcodeDAO();
		}
		
		return zDAO;
	}
	
	/**
	 * Statement의 사용
	 * @param dong
	 * @return
	 * @throws SQLException
	 * @throws IOException
	 */
	public List<ZipcodeDTO> useStmtSelectZipcode(String dong) throws SQLException, IOException{
		List<ZipcodeDTO> list = new ArrayList<ZipcodeDTO>();
		
		//1.드라이버 로딩
		//2.커넥션 얻시
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		GetConnection gc = GetConnection.getInstance();
		
		try {
			con = gc.getConn();
		//3.쿼리문 생성객체 얻기
			stmt = con.createStatement();
		//4.쿼리문 수행 후 결과 얻기
			StringBuilder selectZipcode = new StringBuilder();
			selectZipcode
			.append("	select zipcode, sido, gugun, dong, nvl(bunji, ' ') bunji	")
			.append("	from zipcode	")
			.append("	where dong like '").append(injectStrBlock(dong)).append("%'	");
			
			System.out.println(injectStrBlock(dong));
			
			rs = stmt.executeQuery(selectZipcode.toString());
			
			ZipcodeDTO zDTO = null;
			
			while(rs.next()) {
				zDTO = new ZipcodeDTO(rs.getString("zipcode"), rs.getString("sido"), rs.getString("gugun"),
						rs.getString("dong"), rs.getString("bunji"));
				
				list.add(zDTO);
			}
		} finally {
		//5.연결 끊기
			gc.dbClose(con, stmt, rs);
		}
		
		return list;
	}
	
	/**
	 * 쿼리문에 관련된 문자열을 치환
	 * @param dong
	 * @return
	 */
	public String injectStrBlock(String dong) {
		String str = dong;
		
		if(!str.isEmpty()) {
			str.replaceAll(" ", "").replaceAll("union", "").replaceAll("select", "");
		}
		
		
		return str;
	}
	
	/**
	 * PreparedStatement의 사용
	 * @param dong
	 * @return
	 * @throws SQLException
	 * @throws IOException
	 */
	public List<ZipcodeDTO> usePstmtSelectZipcode(String dong) throws SQLException, IOException{
		List<ZipcodeDTO> list = new ArrayList<ZipcodeDTO>();
		
		//1.드라이버 로딩
		//2.커넥션 얻시
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		GetConnection gc = GetConnection.getInstance();
		
		try {
			con = gc.getConn();
		//3.쿼리문 생성객체 얻기
			StringBuilder selectZipcode = new StringBuilder();
			selectZipcode
			.append("	select zipcode, sido, gugun, dong, nvl(bunji, ' ') bunji	")
			.append("	from zipcode	")
			.append("	where dong like ?||'%'	");
//			.append("	where dong like '?%'	"); //bind 변수는 % 문자열과 합쳐졌을 때 인식을 못 하는 문제
			
			
			pstmt = con.prepareStatement(selectZipcode.toString());
			
			//4.바인드 변수에 값 설정
			pstmt.setString(1, dong);
			
		//5.쿼리문 수행 후 결과 얻기
			rs = pstmt.executeQuery();
			
			ZipcodeDTO zDTO = null;
			
			while(rs.next()) {
				zDTO = new ZipcodeDTO(rs.getString("zipcode"), rs.getString("sido"), rs.getString("gugun"),
						rs.getString("dong"), rs.getString("bunji"));
				
				list.add(zDTO);
			}
		} finally {
		//6.연결 끊기
			gc.dbClose(con, pstmt, rs);
		}
				
				
		return list;
	}
	
}
