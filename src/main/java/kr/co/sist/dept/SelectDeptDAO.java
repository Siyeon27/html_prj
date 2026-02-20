package kr.co.sist.dept;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.session.SqlSession;

import kr.co.sist.dao.MyBatisHandler;

public class SelectDeptDAO {
	private static SelectDeptDAO sDAO;
	
	private SelectDeptDAO() {}
	
	public static SelectDeptDAO getInstance() {
		if(sDAO == null) {
			sDAO = new SelectDeptDAO();
		}//end if
		
		return sDAO;
	}//getInstance
	
	public List<DeptDomain> selectAllDept() throws PersistenceException {
		List<DeptDomain> list = null;
		
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(false);
		
		list = ss.selectList("kr.co.sist.dept.selectAllDept");
		
		if(ss != null) { ss.close(); }
		
		return list;
	}//selectAllDept
}//class
