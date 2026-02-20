package kr.co.sist.dept;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;

public class SelectDeptService {
	private static SelectDeptService ss;
	
	private SelectDeptService() {}
	
	public static SelectDeptService getInstance() {
		if(ss == null) {
			ss = new SelectDeptService();
		}//end if
		
		return ss;
	}//getInstance
	
	public List<DeptDomain> searchAllDept() {
		List<DeptDomain> list = null;
		
		SelectDeptDAO sdDAO = SelectDeptDAO.getInstance();
		
		try {
			list = sdDAO.selectAllDept();
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return list;
	}//searchAllDept
}//class
