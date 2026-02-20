package day0904;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JTextField;

/**
 * UseItemDesign 윈도우의 
 * 아이템 이벤트(JComboBox), 액션 이벤트(JTextField)를 처리하는 클래스
 */
public class UseItemEvent /*extends MouseAdapter*/ implements ActionListener, ItemListener {
	private UseItemDesign uid;
	
	public UseItemEvent(UseItemDesign uid) {
		this.uid = uid;
	}//UseItemEvent
	
	
	
	private boolean flag;
	
	@Override
	public void itemStateChanged(ItemEvent e) {
		if(flag) {
			//JComboBox가 선택되고, 0번 인텍스가 아니라면
			int idx = uid.getJcbTld().getSelectedIndex();
			if(idx != 0) {
				//선택한 인덱스(view) 번째 값(model)을 가져오고
				String selectedTld = uid.getDcbmTld().getElementAt(idx);
				//JTextField 설정
				uid.getJtfDomain().setText(selectedTld);
				//JTextField에 커서를 위치
				uid.getJtfDomain().requestFocus();
			}//end if
		}//end if
		flag = !flag;
	}//itemStateChanged

//	@Override
//	public void mouseClicked(MouseEvent e) {
//		System.out.println("asdf");
//	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		//메일과 도메인을 얻어서
		JTextField jtfEmail = uid.getJtfEmail();
		JTextField jtfDomailField = uid.getJtfDomain();
		
		String mail = jtfEmail.getText();
		String domain = jtfDomailField.getText();
		
		if(!"".equals(mail)) {
			///Jlabel은 \n으로 줄을 변경할 수 없음<html> 태그 사용 시 가능
			//HTML tag(<br>)를 사용하면 줄 변경 가능
			uid.getJlblOutput().setText("<html>입력 메일: <br>" + mail + "@" + domain + "</html");
			jtfEmail.setText("");
			jtfDomailField.setText("");
			jtfEmail.requestFocus();
		}//end if
		
	}//actionPerformed
}//class
