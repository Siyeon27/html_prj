package day0814;

public class Exam0814_2 {
	public void useExam0814_1(int ordNum, int mulNum) {
		Exam0814_1 ex = new Exam0814_1();
		
		ex.printOrd(ordNum);
		ex.printMulTable();
		ex.printMulTable(mulNum);
		ex.printReverse();
	}
	
	public static void main(String[] args) {
		Exam0814_2 ex = new Exam0814_2();
		
		ex.useExam0814_1(2, 8);
	}
}
