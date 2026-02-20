package day0901.exam0901;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.swing.JOptionPane;

public class Exam0901 {
	private static final String ADD_STUDENT_MENU = "1";
	private static final String PRINT_STUDENT_MENU = "2";
	private static final String DELETE_STUDENT_MENU = "3";
	private static final String EXIT_PROGRAM_MENU = "4";
	
	private int studentNum = 1;
	private Map<Integer, StudentDTO> mapStu = new HashMap<Integer, StudentDTO>();
	private String selectedMenu = "";
	private int totalScore = 0;
	
	public Exam0901() {
		menu();
	}//Exam0901
	
	public void menu() {
		boolean endFlag = false;
		do {
			selectedMenu = JOptionPane.showInputDialog("아래의 메뉴를 입력해주세요\n1.입력 2.출력 3.삭제 4.종료");
			
			if(!selectedMenu.equals("") || selectedMenu != null) {
				switch (selectedMenu) {
				case ADD_STUDENT_MENU: addStudent(); break;
				case PRINT_STUDENT_MENU: printStudent(); break;
				case DELETE_STUDENT_MENU: deleteStudent(); break;
				case EXIT_PROGRAM_MENU: JOptionPane.showMessageDialog(null, "사용해주셔서 감사합니다"); endFlag = true; break;
				default: JOptionPane.showMessageDialog(null, "잘못된 입력입니다 다시 입력해주세요");
			
				}//end switch
			}//end if
		} while (!endFlag); //end do
	}//end menu
	
	public void addStudent() {
		String inputStudent = JOptionPane.showInputDialog("번호,이름,자바점수,오라클점수,총점을 입력해주세요\n입력 예)1.루피,50,60");
		String[] studentArr = inputStudent.split(",");
		
		if(studentArr.length == 3) {
			int javaScore = Integer.parseInt(studentArr[1]);
			int oracleScore = Integer.parseInt(studentArr[2]);
			StudentDTO student = new StudentDTO(studentArr[0], javaScore, oracleScore);
			mapStu.put(studentNum, student);
			studentNum++;
		} else {
			JOptionPane.showMessageDialog(null, "잘못된 입력입니다 다시 입력해주세요");
		}//end if
	}//addStudent
	
	public void printStudent() {
		StudentDTO std = new StudentDTO();
		
		System.out.println("번호\t이름\t자바점수\t오라클점수\t총점");
		
		Set<Integer> keySet = mapStu.keySet();
		
		for(int key : keySet) {
			std = mapStu.get(key);
			totalScore = std.GetJavaScore() + std.getOracleScore();
			
			System.out.println(key + "\t" + std.getName() + "\t" + 
					std.GetJavaScore() + "\t" + std.getOracleScore() + "\t" + totalScore);
			totalScore = 0;
		}//end for
		System.out.println("------------------------------------------");
	}//printStudent
	
	public void deleteStudent() {
		String deleteString = JOptionPane.showInputDialog("삭제할 학생의 번호를 입력해주세요");
		
		Set<Integer> keySet = mapStu.keySet();
		
		int deleteNum = Integer.parseInt(deleteString);
		
		for(int key : keySet) {
			if(deleteNum == key) {
				mapStu.remove(key);
			}//end if
		}//end for
	}//deleteStudent
	
}//end class
