package day0904;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// Event 처리 리스너를 상속, 구현(대부분은 구형)
public class HasaEvent implements ActionListener {
	private HasaDesign hd; // 이벤트는 디자인을 가지고 있다.
	// = 이벤트는 디자인에 제공된 컴포넌트를 사용할 수 있다
	
	public HasaEvent(HasaDesign hd) {
		this.hd = hd;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("이벤트 객체: " + e);
		
		//이벤트가 발생했을 때 사용자에게 제공할 코드
		JOptionPane.showMessageDialog(hd, "버튼이 눌렸습니다!");
	}

}
