package day0911;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import javax.swing.JOptionPane;

import day0908.TobaccoException;

public class Test {
	private StringBuilder sbError = new StringBuilder();
	
	public void work() throws TobaccoException {
		if(new Random().nextBoolean()) {
			throw new TobaccoException();
		}//end if
		
		System.out.println("예외가 발생하지 않은 정상적인 상황");
	}//work
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		Test t = new Test();
		
		try {
			t.work();
			System.out.println("정상적인 업무 처리 후 코드");
		} catch (TobaccoException e) {
			JOptionPane.showMessageDialog(null, "죄송합니다. 잠시 후 다시 시도해보세요");
//			("업무처리 method에서 문제(정상적으로 처리되지 않음) 예외가 발생했을 때 이후 코드");
			//예외가 발생했을 때 c:/dev/temp/err_20250911.log 파일을 만들고 예외의 내용을 출력하기
			
			File dir = new File("c:/dev/temp");
			
			if(!dir.exists()) {
				dir.mkdir();
			}//end if
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			File file = new File(dir.getAbsoluteFile() + File.separator + sdf.format(new Date()) + ".log");
			
			try(PrintWriter pw = new PrintWriter(new FileWriter(file))){
				e.printStackTrace(pw);
			} catch (IOException ie) {
				//로그파일이 정상적으로 생성되지 않았을 때
			}
		}//catch
	}//main
}//class
