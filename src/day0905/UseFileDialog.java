package day0905;

import java.awt.FileDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class UseFileDialog extends JFrame implements ActionListener {
	private JButton jbtnOpen, jbtnSave, jbtnOpenFileChooser, jbtnSavenFileChooser;
	
	public UseFileDialog() {
		super("파일 다이얼로그 연습");
		
		jbtnOpen = new JButton("열기");
		jbtnSave = new JButton("저장");
		
		jbtnOpenFileChooser = new JButton("열기");
		jbtnSavenFileChooser = new JButton("저장");
		
		JPanel jpCenter = new JPanel();
		jpCenter.setBorder(new TitledBorder("파일 다이얼로그"));
		
		jpCenter.add(jbtnOpen);
		jpCenter.add(jbtnSave);
		jpCenter.add(jbtnOpenFileChooser);
		jpCenter.add(jbtnSavenFileChooser);
		
		add("Center", jpCenter);
		
		jbtnOpen.addActionListener(this);;
		jbtnSave.addActionListener(this);;
		jbtnOpenFileChooser.addActionListener(this);;
		jbtnSavenFileChooser.addActionListener(this);;
		
		setBounds(100, 100, 400, 200);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//UseFileDialog
	
	@Override
	public void actionPerformed(ActionEvent ae) {
//		System.out.println(ae.getActionCommand());
		
		//ae.getActionCommand() 이벤트를 발생시킨 대상의 Label(열기)을 문자열로 얻는 일
		if(ae.getSource() == jbtnOpen) {
			openFileDialog();
		}//end if
		
		if(ae.getSource() == jbtnSave) {
			saveFileDialog();
		}//end if
		
		if(ae.getSource() == jbtnOpenFileChooser) {
			openFileChooser();
		}//end if
		
		if(ae.getSource() == jbtnSavenFileChooser) {
			saveFileChooser();
		}//end if
	}//actionPerformed
	
	public void openFileDialog() {
		FileDialog fdOpen = new FileDialog(this, "자바 파일- 열기", FileDialog.LOAD);
		fdOpen.setVisible(true);
		
		String dir = fdOpen.getDirectory();
		String file = fdOpen.getFile();
		
		//파일을 선택한 경우에만 타이틀바에 설정
		if(file != null) {
			setTitle("열기: " + dir + file);
		}
		
	}//openFileDialog
	
	public void saveFileDialog() {
		FileDialog fdSave = new FileDialog(this, "자바 파일- 저장", FileDialog.SAVE);
		fdSave.setVisible(true);
		
		String dir = fdSave.getDirectory();
		String file = fdSave.getFile();
		
		//파일을 선택한 경우에만 타이틀바에 설정
		if(file != null) {
			setTitle("저장: " + dir + file);
		}
		
	}//saveFileDialog
	
	public void openFileChooser() {
		//생성
		JFileChooser jfcOpen = new JFileChooser();
		//보여주기
		jfcOpen.showOpenDialog(this);
		
		File file = jfcOpen.getSelectedFile();
		
		if(file != null) {
			setTitle("jfc 열기: " + file.getAbsolutePath());
			//콘솔에 파일의 크기,
			//권한정보(읽기 가/불가 쓰기 가/불가 실행 가/불가) 문자열로 출력
			
			System.out.println("파일의 크기: " + file.length());
			System.out.println("::권한 정보::");
			System.out.println("읽기: " + (file.canRead()?"읽기 가능":"읽기 불가능"));
			System.out.println("쓰기: " + (file.canWrite()?"쓰기 가능":"쓰기 불가능"));
			System.out.println("실행: " + (file.canExecute()?"실행 가능":"실행 불가능"));
		}
	}//openFileChooser
	
	public void saveFileChooser() {
		//생성
		JFileChooser jfcSave = new JFileChooser();
		//보여주기
		jfcSave.showSaveDialog(this);
		
	}//saveFileChooser
	
	public static void main(String[] args) {
		new UseFileDialog();
	}//main
}//class
