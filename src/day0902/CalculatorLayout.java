package day0902;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

//1. 윈도우 컴포넌트 상속
public class CalculatorLayout extends JFrame {
	public CalculatorLayout() {
		super("여러개의 Layout 사용");
		
		//2. 일반 컴포넌트 생성(JButton - 12, JTextField - 1)
		String[] btnLabelArr = "7,8,9,4,5,6,1,2,3,+/-,0,.".split(",");
		JButton[] jbtnNumberPad = new JButton[btnLabelArr.length];
		JTextField jtfNumberView = new JTextField(40);
		
		//3. 컨테이터 컴포넌트 생성(JPanel: GridLayout(4, 3))
		JPanel jpNumberPad = new JPanel();
		jpNumberPad.setLayout(new GridLayout(4, 3));
		
		//4. 일반 컴포넌트를 컨테이너 컴포넌트에 배치
		Font font = new Font("맑은 고딕", Font.BOLD, 30);
		
		for(int i = 0; i < jbtnNumberPad.length; i++) {
			//JButton의 각 방을 생성
			jbtnNumberPad[i] = new JButton(btnLabelArr[i]);
			jbtnNumberPad[i].setFont(font);
			//컨테이너 컴포넌트에 배치
			 jpNumberPad.add(jbtnNumberPad[i]);
		}//end for
		jtfNumberView.setFont(font);
		
		//5. 컴포넌트들을 윈도우 컴포넌트에 배치
		add("North", jtfNumberView);
		add("Center", jpNumberPad);
		//6. 윈도우 크기 설정
		setSize(280, 340);
		
		//7. 윈도우 가시화
		setVisible(true);
		
		//8. 윈도우 종료 처리
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}//CalculatorLayout
	
	public static void main(String[] args) {
		new CalculatorLayout();
	}//main
}//class
