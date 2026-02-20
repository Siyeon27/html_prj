package day0903;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

//1. 윈도우 컴포넌트 상속
public class Exam0903 extends JFrame implements ActionListener{
	//3. 컨테이너 컴포넌트 생성
	private JLabel jLabel;
	private JList<String> jlStudent;
	private JLabel buttonLable;
	private String[] studentData;
	private DefaultListModel<String> dlm;
	private JTextField jtf;
	private int idx = 0;
	
	public Exam0903() {
		super("윈도우 컴포넌트");
		
		//2. 일반 컴포넌트를 생성
		String[] columnElements = {"번호", "이름", "나이", "전화번호"};
		
		//4. Model 객체 생성
		JPanel jp = new JPanel();
		
		for(int i = 0; i < columnElements.length; i++) {
			jp.add(new JLabel(columnElements[i]));
			jp.add(jtf = new JTextField(10));
		}
		
		jlStudent = new JList<String>();
		
		//5. View 객체 생성
		
		
		//6. 배치 관리자를 설정
		jp.setLayout(new GridLayout(4, 2));
		
		//7. 컴포넌트 배치
		add(jp,BorderLayout.WEST);
		
		//8. 크기설정, 가시화, 종료처리
		setSize(450, 400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}//Exam0903
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String student = jtf.getSelectedText();
		if(student != null && !"".equals(student)) {
			studentData[idx] = student;
			jlStudent.setListData(studentData);
			idx++;
		}
	}
	
	public static void main(String[] args) {
		new Exam0903();
	}//main

}//class
