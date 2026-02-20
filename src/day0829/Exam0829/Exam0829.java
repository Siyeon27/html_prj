package day0829.Exam0829;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

/**
 * 아래의 입력을 받는 메뉴를 계속 제공
 * 	1 입력: 이름과 점수를 CSV 형태로 받는 InputDialog 제공하고 확연을 누르면
 * 			이름과 나이를 DTO에 저장하고 DTO를 List에 저장한다
 * 	2 입력: List에 들어있는 모든 DTO를 꺼내와서 콘솔에 출력한다(번호\t이름\t나이)
 * 			평균 나이 출력
 * 	3 입력: 콘솔에 "감사합니다" 출력, 프로그램 종료
 */
public class Exam0829 {
	private String menuFlag = "";
	public List<Exam0829DTO> dTOs = new ArrayList<Exam0829DTO>();
	
	public Exam0829() { 
		inputDialog();
	}//Exam0829
	
	public void inputDialog() {
		int idx = 1;
		String inputDTO = "";
		String[] dTOArray;
		
		while(!menuFlag.equals("3") ) {
			menuFlag = JOptionPane.showInputDialog("아래의 메뉴를 입력해주세요.\n 1. 입력, 2. 출력, 3. 종료");
			
			if(menuFlag==null) {
				break;
			}//end if
			
			if(menuFlag.equals("1")) {
				inputDTO = JOptionPane.showInputDialog("이름과 점수를 CSV 형식으로 입력해주세요.\n입력 예)이름,나이");
				
				dTOArray = inputDTO.split(",");
				
				if(dTOArray.length != 2) {
					JOptionPane.showMessageDialog(null, "올바른 입력이 아닙니다.");
				} else {
					if(!saveDTO(idx, dTOArray[0], dTOArray[1])) {
						JOptionPane.showMessageDialog(null, "올바른 입력이 아닙니다.");
					}// end if
					
					idx++;
				}//end if
			} else if(menuFlag.equals("2")) {
				printDTO();
			}//end if
		}//end while
		
		if(menuFlag == null || menuFlag.equals("3")) {
			System.out.println("감사합니다.");
		}//end if
		
	}//inputDialog
	
	public boolean saveDTO(int num, String name, String age) {
		Exam0829DTO ex = new Exam0829DTO(num, name, Integer.parseInt(age));
		
		return dTOs.add(ex);
	}
	
	public void printDTO() {
		int ageTotal = 0;
		
		for(Exam0829DTO studentDTO : dTOs) {
			ageTotal += studentDTO.getAge();
			
			System.out.println(studentDTO.getNum() + "\t" + studentDTO.getName()
			 + "\t" + studentDTO.getAge());
		}
		
		System.out.println("-------------------");
		System.out.println("평균 나이: " + (ageTotal / dTOs.size()));
	}
	
	public static void main(String[] args) {
		new Exam0829();
	}
}
