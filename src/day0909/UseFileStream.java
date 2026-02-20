package day0909;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class UseFileStream {
	public void useFileInputStream() throws IOException {
		//1. 목적지 파일의 Stream을 연결
		File file = new File("C:/dev/temp/java_read.txt");
		
		if(!file.exists()) {
			System.out.println(file + "파일의 경로를 확인해주세요");
			return;
		}//end if //return은 if문만 끝난게 아닌가? 어떻게 여기서 예외처리가 된거지?
		
		FileInputStream fis = null;
		
		try {
			fis = new FileInputStream(file); //FileNotFoundException
			//2. 연결된 파일의 내용을 읽어들이기
//			int readData = fis.read();
//			System.out.println(readData);
			
			int readData = 0;
			//스트림에서 읽어들인 값이 EOF(-1)이니 아니라면
			while( (readData=fis.read()) != -1) {
				System.out.print(readData);
			}//end while
			
		} finally {
			//반드시 연결을 끊어야 한다
			if(fis != null) {
				fis.close();
			}
		}
	}//useFileInputStream
	
	/**
	 * 8bit stream과 16bit stream을 연결하여 사용 (한글을 제대로 읽어들일 수 있다)
	 * try~with~resources 사용
	 */
	public void useBinaryStreamJoinStringStream() {
		//0. File 객체 사용(File의 정보를 얻기)
		File file = new File("C:/dev/temp/java_read.txt");
		
		if(!file.exists()) {//파일이 존재하지 않으면
			return;
		}//end if
		
		//1. 스트링을 연결하여 확장한다
		//읽어들인 파일의 내용이 주민번호 형식을 가지고 있다면 주민번호를 제거하여 보여준다
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(
				new FileInputStream(file)))) {
			//2. 파일에서 한 줄을 읽어들인다
//			System.out.println(br.readLine());
			
			//파일의 끝(EOF = null까지 읽어들인다
			String temp = "";
			String info = "";
			
			while((temp = br.readLine()) != null) {
				System.out.println(temp.replaceAll("\\d{6}-\\d{7}", ""));
			}
			
		} catch (IOException ie) {
			ie.printStackTrace();
		}
	}//useBinaryStreamJoinStringStream
	
	public void useFileReader() {
		//0. File과 연결하기
		File file = new File("C:/dev/temp/java_read.txt");
		
		//1. 16bit Stream을 연결: 독자 포멧이 없는 txt 파일을 읽기 위해서
		try(BufferedReader br = new BufferedReader(new FileReader(file))) {
			String readData = "";
			StringBuilder sbData = new StringBuilder();
			
			while((readData = br.readLine()) != null) {
				sbData.append(readData).append("\n");
			}
			
//			System.out.println(sbData);
			
			JTextArea jta = new JTextArea(sbData.toString(), 10, 40);
//			jta.setEditable(false);
			jta.setLineWrap(true); //행의 단어가 지정한 컬럼수와 같다면 자동 줄변경
			jta.setWrapStyleWord(true); //단어를 보호(단어별로 줄을 변경하고 한글 안 됨)
			JScrollPane jsp = new JScrollPane(jta);
			
			JOptionPane.showMessageDialog(null, jsp);
			
		} catch (IOException ie) {
			
		}//end catch
	}//useFileReader
	
	public static void main(String[] args) {
		UseFileStream ufs = new UseFileStream();
		
		try {
			ufs.useFileInputStream(); // 한글이 깨짐
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("\n----------------");
		ufs.useBinaryStreamJoinStringStream();
		System.out.println("----------------");
		ufs.useFileReader();
	}//main
}//class
