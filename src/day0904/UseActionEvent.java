package day0904;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

//1. 윈도우 컴포넌트 상속, 이벤트 처리 Listener 구현
public class UseActionEvent extends JFrame implements ActionListener {
	//이벤트 처리와 관련 있는 컴포넌트를 선언
	private JTextField jtfName;
	private JTextArea jtaNameView;
	
	public UseActionEvent() {
		super("여러개의 Layout 사용");
		//2. 일반 컴포넌트를 생성
		//BorderLayout에 North에 들어갈 컴포넌트
		JLabel jlblName = new JLabel("이름");
		jtfName = new JTextField(20);
		JButton jbtnInput = new JButton("입력");//버튼은 이벤트를 발생시키지만 비교할 일이 없어서
		//field에 올리지 않는다. 버튼이 여러개고 비교할 일이 있다면 올림
		//2-1. Event에 등록
		jbtnInput.addActionListener(this);//버튼이 눌려도
		jtfName.addActionListener(this); //TextField에서 엔터를 쳐도 
		
		//글꼴 객체 생성
		Font font = new Font("휴먼편지체", Font.BOLD, 25);
		//컴포넌트에 글꼴을 적용
		jlblName.setFont(font);
		jtfName.setFont(font);
		jbtnInput.setFont(font);
		
		//BorderLayout에 Center에 들어갈 컴포넌트
		jtaNameView = new JTextArea();
		
		jtaNameView.setFont(new Font("Consolas", Font.ITALIC | Font.BOLD, 30));
		
		//Foreground color- (글자색 변경)
		jtfName.setForeground(Color.blue);
		jlblName.setForeground(new Color(0,129,0));
		jbtnInput.setForeground(new Color(0xFF0000));
		
		jtaNameView.setForeground(new Color(0x326AB5));
		
		//Background colot - 바닥 색 변경
		jtfName.setBackground(Color.gray);
		jlblName.setOpaque(false); //불투명도를 활성화해야 바닥 색이 설정됨
		jlblName.setBackground(new Color(0xB87D0C)); //색 안 들어감, 불투명도가 사용된 컴포넌트
		jbtnInput.setBackground(new Color(0xB87D0C)); 
		
		jtaNameView.setBackground(new Color(0xC7B571));
		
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
		add(BorderLayout.CENTER, jspJtaNameView); //has a 관계를 가진 JScrollPane 배치
		
		//6. window크기 설정
		setSize(500, 400);
		
		//7. 윈도우 가시화
		setVisible(true);
		
		//8. 윈도우 종료 처리
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//MultipleLayout
	
	//3. 이벤트가 발생되었을 때 호출될 method를 Override
	@Override
	public void actionPerformed(ActionEvent e) {
		//JTextField에 값을 받아와서
		String name = jtfName.getText();
		//값이 존재하면
		if(!name.isEmpty()) {
			//JTextArea에서 붙여주고
			jtaNameView.append(name);
			jtaNameView.append("\n");
			//JTextField의 입력 값을 초기화
			jtfName.setText("");
			//커서를 JTextField에 위치시킴
			jtfName.requestFocus();
		}
	}//actionPerformed
	
	public static void main(String[] args) {
		new UseActionEvent();
	}//main

}//class
