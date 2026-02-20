package day0902;

import java.awt.Font;
import java.awt.GridLayout;
import java.util.Calendar;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * 달력 출력, 각 일은 JButton, 현재 월의 날짜만 풀력<br>
 * Calendar을 쓰든 LocalDate를 쓰든 출력만 되면 ok
 */
//1. 윈도우 컴포넌트 상속
public class Exam0902 extends JFrame {
	public static final int WEEKEND_DATE = 7;
	public Exam0902() {
		super("달력 출력");
		
		//2. 일반 컴포넌트 생성
		//달력 생성
		StringBuilder stringDateFormat = new StringBuilder();
		Calendar calendar = Calendar.getInstance();
		int calMaxDateofMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
		
		for(int i = 1; i < calendar.get(Calendar.DAY_OF_WEEK) - 1; i++) {
			stringDateFormat.append(",");
		}
		
		for(int i = 1; i < calMaxDateofMonth + 1; i++) {
			stringDateFormat.append(i).append(",");
		}
		
		stringDateFormat.setLength(stringDateFormat.length()-1);
		
		String[] stringDateArr = stringDateFormat.toString().split(",");
		JButton[] buttonDateArr = new JButton[stringDateArr.length + WEEKEND_DATE];
		
		//3. 컨테이터 컴포넌트 생성
		JPanel jpCalendar = new JPanel();
		jpCalendar.setLayout(new GridLayout(6, 7));
		
		//4. 일반 컴포넌트를 컨테이너 컴포넌트에 배치
		Font font = new Font("맑은 고딕", Font.BOLD, 20);
		
		buttonDateArr[0] = new JButton("일요일");
		buttonDateArr[1] = new JButton("월요일");
		buttonDateArr[2] = new JButton("화요일");
		buttonDateArr[3] = new JButton("수요일");
		buttonDateArr[4] = new JButton("목요일");
		buttonDateArr[5] = new JButton("금요일");
		buttonDateArr[6] = new JButton("토요일");
		
		jpCalendar.add(buttonDateArr[0]).setFont(font);
		jpCalendar.add(buttonDateArr[1]).setFont(font);
		jpCalendar.add(buttonDateArr[2]).setFont(font);
		jpCalendar.add(buttonDateArr[3]).setFont(font);
		jpCalendar.add(buttonDateArr[4]).setFont(font);
		jpCalendar.add(buttonDateArr[5]).setFont(font);
		jpCalendar.add(buttonDateArr[6]).setFont(font);
		
		for(int i = 0; i < stringDateArr.length; i++) {
			buttonDateArr[i + WEEKEND_DATE] = new JButton(stringDateArr[i]);
			jpCalendar.add(buttonDateArr[i + WEEKEND_DATE]);
		}
		
		System.out.println(buttonDateArr.length);
		
		for(int i = stringDateArr.length + WEEKEND_DATE; i < buttonDateArr.length; i++) {
			buttonDateArr[i] = new JButton("");
			jpCalendar.add(buttonDateArr[i]);
		}
		
		int idx = buttonDateArr.length;
		
		for(int i = 0; i < WEEKEND_DATE - (idx % WEEKEND_DATE); i++) {
			jpCalendar.add(new JButton(""));
		}
		
		//5. 컴포넌트들을 윈도우 컴포넌트에 배치
		add(jpCalendar);
		
		//6. 윈도우 크기 설정
		setSize(800, 600);
		
		//7. 윈도우 가시화
		setVisible(true);
		
		//8. 윈도우 종료 처리
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}//Exam0902
	
	public static void main(String[] args) {
		new Exam0902();
	}//main
}//class
