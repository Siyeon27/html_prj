package day0903;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

//1. Window Component 상속
public class UseMenu extends JFrame {
	public UseMenu() {
		super("메뉴바 사용");
		
		//2. 컴포넌트를 생성
		//메뉴바 생성
		JMenuBar jmb = new JMenuBar();
		//메뉴 생성
		JMenu jmGroup1 = new JMenu("1조");
		JMenu jmGroup2 = new JMenu("2조");
		JMenu jmSub = new JMenu("하위메뉴");
		
		//메뉴 아이템 생성
		JMenuItem jmi = new JMenuItem("하지혜");
		JMenuItem jmi2 = new JMenuItem("안재홍");
		JMenuItem jmi3 = new JMenuItem("임다민");
		
		JMenuItem jmi4 = new JMenuItem("최승준");
		JMenuItem jmi5 = new JMenuItem("이지원");
		JMenuItem jmi6 = new JMenuItem("홍길동");
		//메뉴에 메뉴 아이템 배치
		jmGroup1.add(jmi);
		jmGroup1.add(jmi2);
		jmGroup1.add(jmi3);
		
		jmGroup2.add(jmi4);
		jmGroup2.add(jmi5);
		jmGroup2.addSeparator();
		jmGroup2.add(jmi6);
		jmGroup2.add(jmSub);
		
		//하위 메뉴에 메뉴 아이템을 배치
		jmSub.add(new JMenuItem("이것이 자바다"));
		jmSub.add(new JMenuItem("리눅스 실습"));
		jmSub.add(new JMenuItem("AWS 인프라 구축"));
		
		//메뉴바에 메뉴를 배치
		jmb.add(jmGroup1);
		jmb.add(jmGroup2);
		
		JTextArea jta = new JTextArea();
		JScrollPane jsp = new JScrollPane(jta);
		
		//3. 배치관리자 설정
		
		//4. 컴포넌트 배치
		add("Center", jsp);
		
		//메뉴바를 프레임에 설정
		add("North", jmb);
		
		//5. 윈도우 크기 설정
		setBounds(100, 200, 600, 500);
		
		//6. 윈도우 가시화
		setVisible(true);
		
		//7. 윈도우 종료처리
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//UseMenu
	
	public static void main(String[] args) {
		new UseMenu();
	}//main
}//class
