package day0829;

/**
 * 생성된 달력을 사용하는 클래스
 */
public class RunWork0828 {
	private Work0828 work;
	
	public RunWork0828() {
		work = new Work0828();
	} // useCreateCalendar 객체를 여러 번 불러도 Work0828 클래스는 한 번만 불려짐
	
	/**
	 * 달력 객체 사용
	 */
	private void useCreateCalendar() {
		System.out.println(work.createCalendar(null, null));
		System.out.println(work.createCalendar("", ""));
		System.out.println(work.createCalendar("2025", "8"));
		System.out.println(work.createCalendar("2025", "9"));
	}
	
	public static void main(String[] args) {
		new RunWork0828().useCreateCalendar();
	}//main
}//class
