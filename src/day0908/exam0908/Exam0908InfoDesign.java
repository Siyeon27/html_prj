package day0908.exam0908;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Exam0908InfoDesign extends JDialog {
	private JButton jbtnClose;
	
	public Exam0908InfoDesign(Exam0908Design exd) {
		super(exd, "메모장 정보", true);
		
		JLabel jlblInfo = new JLabel("<html>Java 메모장 Version 1.0<br>"
				+ "이 메모장은 PL(Public License)로<br>"
				+ "아무나 자유롭게 베포, 수정이<br>"
				+ "가능합니다.<br>"
				+ "편하게 사용해주세요</html>");
		add(jlblInfo);
		
		jbtnClose = new JButton("확인");
		JPanel jpSouth = new JPanel();
		jpSouth.add(jbtnClose);
		
		add("South", jpSouth);
		
		Exam0908InfoEvent exi = new Exam0908InfoEvent(this);
		jbtnClose.addActionListener(exi);
		
		setBounds(exd.getX() + 100, exd.getY() + 100, 500, 300);
		setVisible(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
	}

	public JButton getJbtnClose() {
		return jbtnClose;
	}
}
