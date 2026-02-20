package day0826;

/**
 * 1. 영문자 소문자, 영문자 대문자, 숫자로 이루어진 8자리 비밀번호를 생성하여
	StringBuilder에 저장하고 반환하는 일을 하는 method
 * 	- 위의 method를 호출하여 비밀번호를 출력하는 일
 * 2. 로또 번호를 생성하여 int[]로 반환하는 일(1~45까지 중복되는 값 없이 6개의 수)
 * 	- 생성된 로또 번호를 오름차순으로 출력하는 일을 하는 method
 */
public class Exam0826 {
	public StringBuilder randPass() {
		StringBuilder result = new StringBuilder();
		int charNum = 0;
		
		for(int i = 0; i < 8; i++) {
			charNum = (int)((Math.random() * 74) + 48);
			
			if(charNum > 96) {
				result.append((char)charNum);
			}
			
			if(charNum > 65 && charNum < 91) {
				result.append((char)charNum);
			}
			
			if(charNum < 57) {
				result.append((char)charNum);
			}
			
		}
		
		return result;
	}
	
	public void printPass(StringBuilder pass) {
		System.out.println(pass);
	}
	
	public int[] lottery() {
		int[] result = new int[6];
		int num = 0;
		
		for(int i = 0; i < result.length; i++) {
			num = (int)((Math.random() * 44) + 1);
			
			result[i] = num;
		}
		
		return result;
	}
	
	public void printLotteryAsc(int[] lottery) {
		int temp;
		
		//ㅁㅁㅁㅁㅁㅁ
		//i(비교하는 값이어야 하니까 얘가 제일 작은 수여야 함)
		//       j(비교당하는 값이니까 얘는 작던 크던 상관 없음)
		for(int i = 0; i < lottery.length; i++) {
			for(int j = i; j < lottery.length; j++) {
				if(lottery[i] > lottery[j]) {
					temp = lottery[i];
					lottery[i] = lottery[j];
					lottery[j] = temp;
				}
			}
		}
		
		for(int idx : lottery) {
			System.out.print(idx + " ");
		}
	}
	
	public static void main(String[] args) {
		Exam0826 ex = new Exam0826();
		
		ex.printPass(ex.randPass());
		ex.printLotteryAsc(ex.lottery());
	}
}
