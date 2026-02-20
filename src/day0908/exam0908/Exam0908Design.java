package day0908.exam0908;

import java.awt.Dialog;
import java.awt.Font;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;

/**
 * 파일 - 새 글 열기 저장 종료
 * 서식 - 글꼴
 * 도움말 - 메모장 정보
 * 새 글이 눌려지면 JTA 초기화
 * 0911 new! >>JTA에 아무런 내용이 없다면 초기화
 * 0911 new! >>JTA에 내용이 있다면(읽기 -> 읽어들인 내용과 현재 내용이 다른 것이 없다면
 * 0911 new! >>초기화, 있다면 저장할 것인지 물어보고 Y(ConfirmDialog) = 저장 후 새글
 * 0911 new! >>N = 저장x 새글
 * 0911 new! >>아무 내용 없이 새 글이면 저장 여부를 묻고 Y = 저장 후 새글
 * 0911 new! >>N = 저장x 새글
 * 열기가 눌려지면 FileDialog(JFileChooser)를 열기모드로 생성하고 
 * 선택한 파일의 경로와 파일명이 타이틀바에 설정함
 * 자바 메모장 - 열기 파일경로/파일명
 * 0909 new! >>입력 스트림을 사용해서 파일의 내용을 읽어들여 JTA에 출력하는 코드
 * 0911 new! >>JTA에 내용이 있다면(읽기 -> 읽어들인 내용과 현재 내용이 다른 것이 없다면
 * 0911 new! >>선택한 파일 열기, 다르면 저장할 것인지 물어보고 Y(ConfirmDialog) = 저장 후 열기
 * 0911 new! >>N = 저장x 열기
 * 0911 new! >>아무 내용 없이 새 글이면 저장 여부를 묻고 Y = 저장 후 열기
 * 0911 new! >>N = 저장x 열기
 * 저장이 눌려지면 FileDialog(JFileChooszer)를 저장모드로 생성하고
 * 선택한 파일의 경로와 파일명이 타이틀바에 설정함
 * 자바 메모장 - 저장 파일경로/파일명
 * 종료가 눌려지면 메모장 종료
 * 0911 new! >>JTA에 작업한 내용이 있다면 저장할 것인지 물어보고 Y(ConfirmDialog) = 저장
 * 0911 new! >>N = 종료
 * 0911 new! >>열기를 한 이후에 변경된 내용이 없다면 종료
 * 0911 new! >>변경된 내용이 있다면 저장 후 종료
 * 글꼴이 눌려지면 아래 JDialog를 현재 JTextArea에 글꼴적용상태를 설정하여 보여준다
 * 글꼴: 고딕체, 궁서체, Consolas, 새굴림, 맑은 고딕
 * 글꼴 스타일과 크기는 다 하기(프리뷰까지) 각 List가 선책되면 위에 텍스트 필드에 선택한 아이템이
 * 올라가고 미리보기 Label에 글꼴이 반영됨
 * 확인 누르면 현재 Dialog의 글꼴 설정값이 부모창에JTA로 설정됨
 * 0911 new! >>그 후 다음번에 메모장을 실행하면 설정된 글꼴과 크기, 스타일이 그대로 적용되어
 * 0911 new! >>보여져야 함
 * 메모장 정보가 눌려지면 아래 Dialog가 보여짐
 * 타이틀바에 메모장 정보, Java 메모장 Version 1.0
 * 이 메모장은 PL(Public License)로
 * 아무나 자유롭게 베포, 수정이
 * 가능합니다.
 * 편하게 사용해주세요
 * 		확인(눌리면 창 닫힘)
 */
public class Exam0908Design extends JFrame {
	private JMenuItem jmiNewText;
	private JMenuItem jmiOpen;
	private JMenuItem jmiSave;
	private JMenuItem jmiExit;
	private JMenuItem jmiFont;
	private JMenuItem jmiInfo;
	
	private JTextArea jtaMemo;
	private JDialog jdFont;
	
	public Exam0908Design() {
		super("자바 메모장");
		
		JMenuBar jmbMemo = new JMenuBar();
		
		JMenu jmFile = new JMenu("파일");
		JMenu jmFont = new JMenu("글자");
		JMenu jmHelp = new JMenu("도움말");
		
		jmFile.add(jmiNewText = new JMenuItem("새 글"));
		jmFile.add(jmiOpen = new JMenuItem("열기"));
		jmFile.add(jmiSave = new JMenuItem("저장"));
		jmFile.add(jmiExit = new JMenuItem("종료"));
		jmFont.add(jmiFont = new JMenuItem("글꼴"));
		jmHelp.add(jmiInfo = new JMenuItem("메모장 정보"));
		
		jmbMemo.add(jmFile);
		jmbMemo.add(jmFont);
		jmbMemo.add(jmHelp);
		
		jtaMemo = new JTextArea();
		jdFont = new JDialog();
		
		add("North", jmbMemo);
		add(jtaMemo);
		
		Exam0908Event exe = new Exam0908Event(this);
		
		jmiNewText.addActionListener(exe);
		jmiOpen.addActionListener(exe);
		jmiSave.addActionListener(exe);
		jmiExit.addActionListener(exe);
		jmiFont.addActionListener(exe);
		jmiInfo.addActionListener(exe);
		
		setBounds(100, 100, 600, 500);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}//Exam0908
	
	
	
	public JMenuItem getJmiNewText() {
		return jmiNewText;
	}
	public JMenuItem getJmiOpen() {
		return jmiOpen;
	}
	public JMenuItem getJmiSave() {
		return jmiSave;
	}
	public JMenuItem getJmiExit() {
		return jmiExit;
	}
	public JMenuItem getJmiFont() {
		return jmiFont;
	}
	public JMenuItem getJmiInfo() {
		return jmiInfo;
	}
	public JTextArea getJtaMemo() {
		return jtaMemo;
	}
	public JDialog getJdFont() {
		return jdFont;
	}
	
	public void setJmiNewText(JMenuItem jmiNewText) {
		this.jmiNewText = jmiNewText;
	}
	public void setJmiOpen(JMenuItem jmiOpen) {
		this.jmiOpen = jmiOpen;
	}
	public void setJmiSave(JMenuItem jmiSave) {
		this.jmiSave = jmiSave;
	}
	public void setJmiExit(JMenuItem jmiExit) {
		this.jmiExit = jmiExit;
	}
	public void setJmiFont(JMenuItem jmiFont) {
		this.jmiFont = jmiFont;
	}
	public void setJmiInfo(JMenuItem jmiInfo) {
		this.jmiInfo = jmiInfo;
	}
	public void setJtaMemo(JTextArea jtaMemo) {
		this.jtaMemo = jtaMemo;
	}
	public void setJdFont(JDialog jdFont) {
		this.jdFont = jdFont;
	}
	
	public static void main(String[] args) {
		new Exam0908Design();
	}//main
}//class
