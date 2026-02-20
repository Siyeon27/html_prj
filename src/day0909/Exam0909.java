package day0909;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * JOptionPane.showInputDialog를 사용하여 디렉토리를 입력받은 후 
 * 디렉토리를 입력해주세요 A. c:/dev
 * 입력된 문자열이 directory라면 해당 directory 안에 모든 파일과 디렉토리 정보를
 * JOptionPane.showMessageDialog에 JTextArea를 사용하여 출력함
 * 아룸 수정한날짜(12시간제) 유형(폴더/파일) 크기(byte)
 */
public class Exam0909 {
	public void exam0909() {
		String dir = JOptionPane.showInputDialog("디렉토리를 입력해주세요");
		
		File fileDir = new File(dir);
		File file = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd a hh:mm:ss");
		
		if(!fileDir.exists()) {
			return;
		}
		
		String[] files = fileDir.list(); //파일이름들 목록
		
		StringBuilder sbFileInfo = new StringBuilder();
		
		sbFileInfo.append("이릅\t\t\t수정한날짜\t\t\t유형\t\t\t크기\n");
		
		for(String fileName : files) {
			file = new File(dir + file.separator + fileName);
			sbFileInfo.append(file.getName()).append("\t\t\t")
			.append(sdf.format(new Date(file.lastModified()))).append("\t\t\t")
			.append(file.isDirectory()?"폴더":"파일").append("\t\t\t")
			.append(file.length()).append("byte").append("\n");
		}
		
		JTextArea jta = new JTextArea(sbFileInfo.toString(), 10, 40);
		jta.setEditable(false);
		jta.setWrapStyleWord(true);
		JScrollPane jsp = new JScrollPane(jta);
		
		JOptionPane.showMessageDialog(null, jsp);
	}
	
	public static void main(String[] args) {
		Exam0909 ex = new Exam0909();
		ex.exam0909();
	}//main
}//class
