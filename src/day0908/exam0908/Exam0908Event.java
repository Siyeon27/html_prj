package day0908.exam0908;

import java.awt.FileDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.swing.JOptionPane;

public class Exam0908Event implements ActionListener {
	private Exam0908Design exd;
	private Exam0908Process exp;
	
	private File memoDir = new File("c:/dev/memo");
	private File memoFile;
	
	public Exam0908Event(Exam0908Design exd) {
		this.exd = exd;
		exp = new Exam0908Process(exd);
	}

	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == exd.getJmiNewText()) {
			newMemo();
		} else if(ae.getSource() == exd.getJmiOpen()) {
			openFileDialog();
		} else if(ae.getSource() == exd.getJmiSave()) {
			saveFileDialog();
		} else if(ae.getSource() == exd.getJmiExit()) {
			exp.exitMemo();
		} else if(ae.getSource() == exd.getJmiFont()) {
			openFontDialog();
		} else if(ae.getSource() == exd.getJmiInfo()) {
			openInfoDialog();
		}
	}
	
	public boolean ascertainModified(File file) throws IOException {
		boolean flag = false;
		StringBuilder sbOriginalMemo = new StringBuilder();
		String memoTemp = "";
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader
				(new FileInputStream(file)))){
			
			while((memoTemp = br.readLine()) != null) {
				sbOriginalMemo.append(memoTemp).append("\n");
			}
			
			if(exd.getJtaMemo().getText().equals(sbOriginalMemo.toString())) {
				flag = true; //파일이 수정되지 않았으면 true
			}
		}
		
		return flag;
	}
	
	public void newMemo() {
		if(!memoDir.exists()) {
			memoDir.mkdir();
		}
		
		if(exd.getJtaMemo().getText().equals("") || memoFile.equals(null)) {
			exp.newMemo();
			return;
		}
		
		boolean flag = false;
		
		try {
			flag = ascertainModified(new File(memoFile.getAbsolutePath()));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		if(flag) {
			exp.newMemo();
			return;
		}
		
		if(JOptionPane.showConfirmDialog(null, "저장하시겠습니까?")==(JOptionPane.OK_OPTION)) {
			try {
				exp.saveFile(memoFile, exd.getJtaMemo().getText());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void openFileDialog() {
		FileDialog fdOpen = new FileDialog(exd, "자바 파일- 열기", FileDialog.LOAD);
		fdOpen.setVisible(true);
		
		String dir = fdOpen.getDirectory();
		String file = fdOpen.getFile();
		memoFile = new File(dir + File.separator + file);
		
		if(file != null) {
			exd.setTitle(dir + file);
			exp.openFile(new File(dir + file));
		}
	}
	
	public void saveFileDialog() {
		FileDialog fdSave = new FileDialog(exd, "자바 파일- 저장", FileDialog.SAVE);
		fdSave.setVisible(true);
		
		String dir = fdSave.getDirectory();
		String file = fdSave.getFile();
		
		if(file != null) {
			exd.setTitle(dir + File.separator + file);
		}
	}
	
	public void openFontDialog() {
		new Exam0908FontDesign(exd);
	}
	
	public void openInfoDialog() {
		new Exam0908InfoDesign(exd);
	}
}
