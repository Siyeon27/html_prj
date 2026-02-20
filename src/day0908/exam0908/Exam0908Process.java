package day0908.exam0908;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import javax.swing.JFileChooser;

public class Exam0908Process {
	private Exam0908Design exd;
	
	public Exam0908Process(Exam0908Design exd) {
		this.exd = exd;
	}
	
	public void newMemo() {
		exd.getJtaMemo().setText("");
	}
	
	public void saveFile(File file, String memoContext) throws IOException {
		OutputStreamWriter osw = null;
		
		try {
			osw = new OutputStreamWriter(new FileOutputStream(file));
			
			osw.write(memoContext);
		} finally {
			if(osw != null) { osw.close(); }
		}
	}
	
	public void openFile(File file) {
		StringBuilder sbFileContents = new StringBuilder();
		String memoLine = "";
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
			while( (memoLine = br.readLine()) != null ) {
				sbFileContents.append(memoLine).append("\n");
			}
			
		} catch (IOException ioe) {
			ioe.printStackTrace();
		}
		
		exd.getJtaMemo().setText(sbFileContents.toString());
	}
	
	public void exitMemo() {
		exd.dispose();
	}
}
