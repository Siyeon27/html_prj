package day0902;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.TextArea;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

//1. 윈도우 컴포넌트 상속
public class MultipleLayout extends JFrame {
	public MultipleLayout() {
		super("여러개의 Layout 사용");
		//2. 일반 컴포넌트를 생성
		//BorderLayout에 North에 들어갈 컴포넌트
		JLabel jlblName = new JLabel("이름");
		JTextField jtfName = new JTextField(20);
		JButton jbtnInput = new JButton();
		
		//BorderLayout에 Center에 들어갈 컴포넌트
//		JTextArea jtaNameView = new JTextArea();
		TextArea jtaNameView = new TextArea();
		//3. 컨테이너 컴포넌트를 생성
		JPanel jpNorth = new JPanel();
		JScrollPane jspJtaNameView = new JScrollPane(jtaNameView);
		//4. 배치 관리자를 설정
		setLayout(new BorderLayout()); //Frame의 Layout
		jpNorth.setLayout(new FlowLayout()); //Pannel의 Layout
		//5. 컴포넌트를 배치
		//컨테이너 컴포넌트에 일반 컴포넌트 배치
		jpNorth.add(jlblName);
		jpNorth.add(jtfName);
		jpNorth.add(jbtnInput);
		//윈도우 컴포넌트에 컴포넌트를 배치
		add(BorderLayout.NORTH, jpNorth); //North에 Panel 배치
//		add(BorderLayout.CENTER, jtaNameView); //North에 Panel 배치
		add(BorderLayout.CENTER, jspJtaNameView); //has a 관계를 가진 JScrollPane 배치
		//6. window크기 설정
		setSize(450, 400);
		//7. 윈도우 가시화
		setVisible(true);
		//8. 윈도우 종료 처리
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//MultipleLayout
	
	public static void main(String[] args) {
		new MultipleLayout();
	}//main
}//class
