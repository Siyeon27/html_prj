package day0905.exam;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * 입력 버튼이 눌리면 번호 이름 나이 전화ㅁ번호를 defaultlistm에 추가한다(Jlist)
 * 모는 jtextfield가 초기화 되고번호에 커서를 위치시킴
 * 
 * JList의 아이템이 클릭된 후 삭제 버튼이 눌리면 
 * 해당번째 아이템을 삭제
 * JList가 선택되지 않고 클릭된 경우 "삭제할 아이템을 번저 선택해주세요" 를 MessageDialoge를 사용해
 * 출력
 * 
 * JList에 아이템이 클릭되면 번호 이름 나이 전화번호를 JTF에 추가한다
 */
public class Exam0905 extends JFrame {
	//3. 컨테이너 컴포넌트 생성
	private JPanel jp;
	private JLabel jlblResult;
	private JList<String> jlStudent;
	private String[] studentData;
	private DefaultListModel<String> dlm;
	private JTextField jtfNum, jtfName, jtfAge, jtfTel;
	private JButton jbtnConfirm, jbtnDelete, jbtnEndProcess;
	
	public Exam0905() {
		super("윈도우 컴포넌트");
		
		//2. 일반 컴포넌트를 생성
		
		//4. Model 객체 생성
		jp = new JPanel();
		
		jp.add(new JLabel("번호"));
		jp.add(jtfNum = new JTextField(10));
		jp.add(new JLabel("이름"));
		jp.add(jtfName = new JTextField(10));
		jp.add(new JLabel("나이"));
		jp.add(jtfAge = new JTextField(10));
		jp.add(new JLabel("전화번호"));
		jp.add(jtfTel = new JTextField(10));
		
		jlStudent = new JList<String>();
		
		jbtnConfirm = new JButton("입력");
		jbtnDelete = new JButton("삭제");
		jbtnEndProcess = new JButton("종료");
		
//		jlStudent.add(dlm);
		
		JPanel buttonPanel = new JPanel();
		
		buttonPanel.add(jbtnConfirm);
		buttonPanel.add(jbtnDelete);
		buttonPanel.add(jbtnEndProcess);
		
		//5. View 객체 생성
		
		
		//6. 배치 관리자를 설정
		jp.setLayout(new GridLayout(4, 2));
		
		//7. 컴포넌트 배치
		add(jp, BorderLayout.WEST);
		add("East",jlStudent);
		add("South", buttonPanel);
		
		//이벤트 클래스, 등록
		Exam0905Event exe = new Exam0905Event(this);
		
		jbtnConfirm.addActionListener(exe);
		jbtnDelete.addActionListener(exe);
		jbtnEndProcess.addActionListener(exe);
		
		//8. 크기설정, 가시화, 종료처리
		setSize(450, 400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	
	public void setDlm(DefaultListModel<String> dlm) {
		this.dlm = dlm;
	}

	public JTextField getJtfNum() {
		return jtfNum;
	}
	
	public JTextField getJtfName() {
		return jtfName;
	}

	public JTextField getJtfAge() {
		return jtfAge;
	}

	public JTextField getJtfTel() {
		return jtfTel;
	}

	public JPanel getJp() {
		return jp;
	}
	
	public JButton getJbtnConfirm() {
		return jbtnConfirm;
	}

	public JButton getJbtnDelete() {
		return jbtnDelete;
	}

	public JButton getJbtnEndProcess() {
		return jbtnEndProcess;
	}

	public static void main(String[] args) {
		new Exam0905();
	}
}
