package day0904;

import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

/**
 * 문제 has a 관계로 처리하기
 * Map에 
 * id - kim pass - 1234
 * id - kim2 pass - Lee1234
 * id - park pass - q1w2e3r4
 * 
 * UseKeyEvent 틀을 토대로 함
 * id에서 엔터가 눌려지면, 값이 있을 때, 비밀번호로 커서를 이동시키고
 * 값이 없을 때에는 아이디에 커서 존재
 * pass에서 엔터가 눌려지면, 아이디에 값이 있는지 판단하고 값이 있을 때에는
 * 비밀번호로 커서를 이동하고 값이 없을 때에는 아이디에 커서가 존재
 * 비밀번호의 값이 있다면 아이디와 비밀번호를 가지고 Map에 존재하는 값인지 아닌지 판단 후
 * 비밀번호가 일치하면 결과창에 로그인 성공 띄우기
 * 아이디와 비밀번호가 일치하지 않으면 로그인 실패
 */
public class Exam0904 extends JFrame implements KeyListener {
	private JTextField jtfID;
	private JPasswordField jtPassword;
	private JLabel jlblResult;
	
	private String strID;
	private String strPass;
	
	private Map<String, String> mapLogin = new HashMap<String, String>();
	
	public Exam0904() {
		super("윈도우 컴포넌트");
		
		mapLogin.put("kim", "1234");
		mapLogin.put("kim2", "Lee1234");
		mapLogin.put("park", "q1w2e3r4");
		
		jtfID = new JTextField();
		jtPassword = new JPasswordField();
		jlblResult = new JLabel();

		jtfID.setBorder(new TitledBorder("아이디"));
		jtPassword.setBorder(new TitledBorder("비밀번호"));
		jlblResult.setBorder(new TitledBorder("결과"));
		
		setLayout(new GridLayout(3,1));
		add(jtfID);
		add(jtPassword);
		add(jlblResult);
		
		jtfID.addKeyListener(this);
		jtPassword.addKeyListener(this);
		
		setSize(300, 400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//Exam0904

	@Override
	public void keyTyped(KeyEvent e) { }//keyTyped

	@Override
	public void keyPressed(KeyEvent e) { }//keyPressed

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_ENTER) {
			strID = jtfID.getText();
			strPass = jtPassword.getText();
		}
		
		if(e.getSource() == jtfID) {
			if(e.getKeyCode() == KeyEvent.VK_ENTER) {
				if( !strID.equals("") ) {
					jtPassword.requestFocus();
				}//end if
			}//end if
		} else if(e.getSource() == jtPassword) {
			if(e.getKeyCode() == KeyEvent.VK_ENTER) {
				if(!strID.equals("")) {
					jtPassword.requestFocus();
					
					if(!strPass.equals("")) {
						boolean loginFlag = loginCheck(strID, strPass);
						
						if(loginFlag) {
							jlblResult.setText("로그인 성공");
							jtfID.setText("");
							jtPassword.setText("");
							
							jtfID.requestFocus();
						} else {
							jlblResult.setText("로그인 실패");
						}
					}//end if
				} else {
					jtfID.requestFocus();
				}//end if
			}//end if
		}//end if
	}//keyReleased
	
	public boolean loginCheck(String id, String pass) {
		boolean result = false;
		
		Set<String> keySet = mapLogin.keySet();
		
		for(String key : keySet) {
			if(id.equals(key)) {
				if(pass.equals(mapLogin.get(key))) {
					result = true;
				} else {
					break;
				}//end if
			}//end if
		}//end for
		
		return result;
	}//loginCheck
	
	public static void main(String[] args) {
		new Exam0904();
	}//main
}//class
