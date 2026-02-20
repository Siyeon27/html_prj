package day1002;

public class RunWork {
	public static void main(String[] args) {
		Work work = new Work();
		
		System.out.println("오늘의 행운의 번호: " + work.randomNumber());
		
		String msg = "틱탁틱탁미쳐간다챠밍아이즈비켜본다심장감각이없어진마음이다";
		try {
			System.out.println(work.sub(msg));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
