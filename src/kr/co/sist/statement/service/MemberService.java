package kr.co.sist.statement.service;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import kr.co.sist.statement.dao.MemberDAO;
import kr.co.sist.statement.dto.MemberDTO;

public class MemberService {
	private MemberDAO mDAO;
	
	public MemberService() {
		mDAO = new MemberDAO();
	}//MemberService
	
	public boolean addMember(MemberDTO mDTO) {
		boolean flag = false;
		
		try {
			mDAO.insertMember(mDTO); //DB 추가작업이 문제가 없다면
			flag = true;//성공 상태(기본은 실패 상태임)
		} catch (SQLException e) {
			e.printStackTrace();
		}//end catch
		
		return flag;
	}//addMember
	
	/**
	 * 모든 회원을 검색, DTO에 저장된 데이터를 문자열로 반환
	 * @return
	 */
	public List<String> searchAllMember() {
		List<String> list = new ArrayList<String>();
		StringBuilder searchMember = new StringBuilder();
		try {
			List<MemberDTO> tempList = mDAO.selectAllMember();
			SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy a", Locale.UK);
			
			for(MemberDTO mDTO: tempList) {
				searchMember.delete(0, searchMember.length());
				searchMember
				.append(mDTO.getNum()).append(",")
				.append(mDTO.getName()).append(",")
				.append(mDTO.getAge()).append(",")
				.append(mDTO.getGender()).append(",")
				.append(mDTO.getTel()).append(",")
				.append(sdf.format(mDTO.getInput_date()));
				
				list.add(searchMember.toString());
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}
	
	public MemberDTO searchOneMember(int num) {
		MemberDTO mDTO = null;
		
		try {
			mDTO = mDAO.selectOneMember(num);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return mDTO;
	}
	
	/**
	 * 회원 정보를 변경 - 0: 회원 정보 없음, 1: 회원 번호 n개 있음, 2: DB에 문제 발생
	 * @param mDTO
	 * @return
	 */
	public int modifyMember(MemberDTO mDTO) {
		int flag = 0;
		
		try {
			flag = mDAO.updateMember(mDTO);
			//DB 테이블의 회원번호가 PK가 아니라면 flag가 n개가 반환될 수 있다
			//그럴 경우에는 1로 재설정
		} catch (SQLException e) {
			flag = 2;
			e.printStackTrace();
		}
		
		return flag;
	}
	
	/**
	 * 회원 번호를 입력받아서 해당 회원을 삭제하는 일
	 * @param memberNum 삭제할 회원번호
	 * @return
	 */
	public int removeMember(int memberNum) {
		int flag = 0;
		
		try {
			flag = mDAO.deleteMember(memberNum);
			//DB 테이블의 회원번호가 PK가 아니라면 flag가 n개가 반환될 수 있다
			//그럴 경우에는 1로 재설정
		} catch (SQLException e) {
			flag = 2;
			e.printStackTrace();
		}
		
		return flag;
	}
}//class
