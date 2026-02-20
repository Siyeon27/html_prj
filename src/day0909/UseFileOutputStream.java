package day0909;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.swing.JOptionPane;

public class UseFileOutputStream {
	public void useFileOutputStream() throws IOException {
		File dir = new File("c:/dev/temp1");
		
		//0. 디렉토리가 존재하나?
		//디렉토리가 존재하지 않으면 디렉토리 생성하고 존재하면 생성작업은 실행하지 않는다
		if(!dir.exists()) {
			System.out.println("디렉토리 생성: " + dir.mkdir());
		}
		
		boolean createFlag = false;
		//1. 파일은 존재하니?
		//덮어쓸것인지 여부를 confirmDialog로 물어본 후 "확인"이면 덮어쓰고, "아니오", "취소"라면
		//덮어쓰지 않는다
		//파일이 존재하지 않으면 파일을 생성
		File createFile = new File(dir.getAbsolutePath() + File.separator + "java_write.txt");
		
		if(createFile.exists()) {
			int selectedBtn = JOptionPane.showConfirmDialog(null, createFile.getName()
					 + "파일이 존재합니다. 덮어쓰시겠습니까?");
				
			switch(selectedBtn) {
			case JOptionPane.OK_OPTION: createFlag = false; break;
			case JOptionPane.NO_OPTION: createFlag = true; break;
			case JOptionPane.CANCEL_OPTION: createFlag = true; break;
					
			}
		}
			
		if(!createFlag) {
			FileOutputStream fos = null;;
			try {
				fos = new FileOutputStream(createFile);
				int writeData = 65;
				//3. 스트림에 데이터를 기록
				fos.write(writeData); //65가 fos에 기록
				//4. 스트림에 기록된 데이터를 목적지로 분출
				fos.flush();
				System.out.println("목적지 파일에 데이터를 기록하였습니다.");
			} finally {
				if(fos != null ) { fos.close(); }
			}
		}
		
	}//useFileOutputStream
	
	public static void main(String[] args) {
		UseFileOutputStream ufos = new UseFileOutputStream();
		
		try {
			ufos.useFileOutputStream();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}//main
}//class
