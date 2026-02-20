package day0909;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JOptionPane;

public class UseFile {
	public UseFile() {
		
	}//UseFile
	
	public void fileInfo() {
		//1. 생성
		File file = new File("c:/dev/temp/java_read.txt");
		System.out.println(file); // File 클래스에서 toString()을 Override 해서 주소가 나옴
		
		if(file.exists()) {//파일이 존재하는지?
			System.out.println("파일의 크기: " + file.length());
			System.out.println("디렉토리?: " + file.isDirectory());
			System.out.println("파일?: " + file.isFile());
			System.out.println("읽기 권한이 있는지?: " + file.canRead());
			System.out.println("쓰기 권한이 있는지?: " + file.canWrite());
			System.out.println("실행 권한이 있는지?: " + file.canExecute());
			System.out.println("절대경로?: " + file.getAbsolutePath());//경로 여러개
			try {
				System.out.println("규범경로?: " + file.getCanonicalPath());//경로 하나
			} catch (IOException e) {
				e.getStackTrace();
			}
			
			System.out.println("부모 디렉토리?: " + file.getParent());
			System.out.println("파일명?: " + file.getName());
			
			System.out.println(file.getParent() + file.separator + file.getName());
			
			System.out.println("숨김파일?: " + file.isHidden());
			System.out.println("파일이 마지막으로 수정된 날짜?: " + file.lastModified());
			Date date = new Date(file.lastModified());
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd EEEE a HH:mm:ss");
			System.out.println(sdf.format(date));
		}//end if
		
	}//fileInfo
	
	public void createDirectory() {
		//1. 생성할 디렉토리명을 저장하는 파일 생성
		File file = new File("c:/dev/temp2/psy");
		//2. 생성
//		System.out.println("디렉토리 생성: " +  file.mkdir()); //부모 디렉토리가 존재하지 않으면
		//하위 디렉토리를 생성하지 않는다
//		System.out.println("디렉토리 생성: " + file.mkdirs());
		
	}//createDirectory
	
	public void deleteFile(){
		//1. 삭제할 파일 명을 가진 파일 생성
		
		File file = new File("c:/dev/temp/java_read3.txt");
		//2. 삭제
		if(file.exists() && 
				JOptionPane.showConfirmDialog(null, "파일을 삭제하시겠습니까?") 
				== JOptionPane.OK_OPTION) {
			System.out.println("파일 삭제: " + file.delete());
		}
	}//deleteFile
	
	public static void main(String[] args) {
		UseFile uf = new UseFile();
		uf.fileInfo();
//		uf.createDirectory();
		uf.deleteFile();
	}//main
}//class
