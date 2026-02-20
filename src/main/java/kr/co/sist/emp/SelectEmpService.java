package kr.co.sist.emp;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;

public class SelectEmpService {
	private static SelectEmpService ss;
	
	private SelectEmpService() {}
	
	public static SelectEmpService getInstance() {
		if(ss == null) {
			ss = new SelectEmpService();
		}//end if
		
		return ss;
	}//getInstance
	
	public List<EmpDomain> searchEmpInDept(int deptno) {
		List<EmpDomain> list = null;
		
		SelectEmpDAO sdDAO = SelectEmpDAO.getInstance();
		
		try {
			list = sdDAO.selectEmpInDept(deptno);
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return list;
	}//searchAllDept
}//class
