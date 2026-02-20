package day1014;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import kr.co.sist.pstmt.dao.GetConnection;

public class LobDAO {
	private static LobDAO LDAO;
	
	private LobDAO() {
		
	}
	
	public static LobDAO getInstance() {
		if(LDAO == null) {
			LDAO = new LobDAO();
		}
		
		return LDAO;
	}
	
	public void insertFriendsMgr(LobDTO LDTO) throws SQLException, IOException {
		//1. 드라이버 로딩
		//2. 커넥션 얻기
		Connection con = null;
		PreparedStatement pstmt = null;
		
		GetConnection gc = GetConnection.getInstance();
		
		try {
		con = gc.getConn();
		
		//3. 쿼리문 생성객체 얻기
		String insertFriends = "insert into friends_mgr(num, name, email, tel, intro, img, ext) "
				+ "values(seq_friends.nextval,?,?,?,?,?,?)";
		
		pstmt = con.prepareStatement(insertFriends);
		//4. 바인드변수에 값설정
		pstmt.setString(1, LDTO.getName());
		pstmt.setString(2, LDTO.getEmail());
		pstmt.setString(3, LDTO.getTel());
		pstmt.setString(4, LDTO.getIntro());
		pstmt.setBinaryStream(5, LDTO.getImg(), LDTO.getFile().length());
		pstmt.setString(6, LDTO.getExt());
		//5. 쿼리문 수행 후 결과 얻기
		pstmt.executeUpdate();
		} finally {
		//6. 연결 끊기
			gc.dbClose(con, pstmt, null);
		}
	}
	
	/**
	 * BLOB 데이터를 읽얻르이기 위해 String 사용
	 * @return
	 */
	public LobDTO selectFriends(int num) throws SQLException, IOException {
		LobDTO lDTO = null;
		
		//1.
		//2.
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		InputStream is = null;
		FileOutputStream fos = null;
		
		GetConnection gc = GetConnection.getInstance();
		
		try {
			con = gc.getConn();
		//3.
			StringBuilder selectFriend = new StringBuilder();
			
			selectFriend.append("	select name, email, tel, intro, img, ext, input_date	")
			.append("	from friends_mgr	")
			.append("	where num = ?	");
			
			pstmt = con.prepareStatement(selectFriend.toString());
		//4.
			pstmt.setInt(1, num);
		//5.
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				lDTO = new LobDTO();
				
				lDTO.setNum(num);
				lDTO.setName(rs.getString("name"));
				lDTO.setEmail(rs.getString("email"));
				lDTO.setTel(rs.getString("tel"));
//				lDTO.setIntro(rs.getString("intro"));//CLOB: Windows에서는 getString으로 가져올 수 있음
				//CLOB은 4Gbyte 까지의 문자열을 저장할 수 있으므로 별도의 스트림을 연결하여 데이터를 읽어들인다
				StringBuilder intro = new StringBuilder();
				Clob clob =  rs.getClob("intro");
				
				if(clob != null) {
					BufferedReader br = null;
					
					try {
						br = new BufferedReader(clob.getCharacterStream());
						String temp = "";
						
						while((temp = br.readLine()) != null) {
							intro.append(temp).append("\b");
						}
						
						if(br != null) { br.close(); }
						
						lDTO.setIntro(intro.toString());
					} catch(IOException ie) {
						ie.printStackTrace();
					}
				}
				
				lDTO.setExt(rs.getString("ext"));
				lDTO.setInputDate(rs.getDate("input_date"));
				
				//이미지는 스트링을 별도로 연결하여 읽어들여야 함
				Properties prop = new Properties();
				prop.load(new FileInputStream("C:/dev/workspace/jdbc_prj/src/properties/database.properties"));
				
				File dir = new File(prop.getProperty("savePath"));
				
				//디렉토리가 없다면 디렉토리를 생성
				if(!dir.exists()) {
					dir.mkdirs();
				}
				
				//다운로드 되는 파일명은 PK값 + 확장자의 형식
				File file = new File(dir.getAbsolutePath() + File.separator + lDTO.getNum() +"."+ lDTO.getExt());
				
				//출력 스트림 설정
				fos = new FileOutputStream(file); // 파일이 존재하면 덮어쓰고 존재하지 않으면 생성
				
				//입력 스트림을 얻는다
				is = rs.getBinaryStream("img");
				int dataLength = 0;
				
				byte[] readData = new byte[512];
				
				while((dataLength = is.read(readData)) != -1) {//읽어들인 내용이 존재한다면
					//읽어들인 내용의 길이까지를 출력스트림으로 출력
					fos.write(readData, 0, dataLength);
				}
				fos.flush();
			}
		} finally {
		//6.
			if(is != null) { is.close(); }
			if(fos != null) { fos.close(); }
			gc.dbClose(con, pstmt, rs);
		}
		
		return lDTO;
	}
}
