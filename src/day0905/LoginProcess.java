package day0905;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginProcess {
	private Map<String, String> mapLoginData;
	private LoginForm lf;
	
	
	public LoginProcess(LoginForm lf) {
		this.lf = lf;
		mapLoginData = new HashMap<String, String>();
		mapLoginData.put("kim", "1234");
		mapLoginData.put("kim2", "Lee1234");
		mapLoginData.put("park", "q1w2e3r4");
		
		
	}//LoginProcess
	
	public void chkNull() {
		JTextField jtfId = lf.getJtfId();
		JPasswordField jpfPass = lf.getJtPassword();
		JLabel jlblResult = lf.getJlblResult();
		
		String id = jtfId.getText().trim();
		
		if("".equals(id)) {//아이디가 없다면
			jtfId.requestFocus();//커서를 아이디에 위치시키고
			return;//호출한 곳으로 돌아가라(early return)
		}//end if
		
		jtfId.requestFocus();
		
		String pass = new String(jpfPass.getPassword()).trim();
		
		if("".equals(pass)) {
			jpfPass.requestFocus();
			return;
		}//end if
		
		//아이디와 비밀번호가 있는 경우
		String resultMsg = "<html>로그인 실패 -<br> 아이디나 비밀번호를 확인하세요</html>";
		if(login(id, pass)) {
			resultMsg = "로그인 성공!!!";
		}
		
		jlblResult.setText(resultMsg);
		
	}//chkNull
	
	private boolean login(String id, String pass) {
		boolean flag = false;
		
		if(mapLoginData.containsKey(id)) { //아이디가 있음
			flag = mapLoginData.get(id).equals(pass); //비밀번호가 맞으면 true 틀리면 false
		}//end if
		
		return flag;
	}//login
}//class
