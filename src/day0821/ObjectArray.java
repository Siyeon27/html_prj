package day0821;

public class ObjectArray {
	public void processScore(StudentScoreDTO[] ssArr) {
		//일괄처리
		StudentScoreDTO ssDto = null;
		int totalScore = 0;
		
		for(int i = 0; i < ssArr.length; i++) {
			ssDto = ssArr[i];
			totalScore = ssDto.getJava() + ssDto.getOracle() + ssDto.getJdbc();
			
			System.out.printf("%d\t%s\t%d\t%d\t%d\t%d\t%.2f\n",
ssDto.getNum(), ssDto.getName(), ssDto.getJava(), ssDto.getOracle(), ssDto.getJdbc(),
totalScore, totalScore/3.0);
			
		}
	}
	
	public static void main(String[] args) {
		//1. 배열 생성
		StudentScoreDTO[] ssArr = new StudentScoreDTO[4];
		
		//2. 값 할당
		ssArr[0] = new StudentScoreDTO(3, "루피", 67, 75, 83);
		ssArr[1] = new StudentScoreDTO(4, "상디", 77, 85, 73);
		ssArr[2] = new StudentScoreDTO(25, "쵸파", 98, 100, 100);
		ssArr[3] = new StudentScoreDTO(6, "나미", 88, 89, 83);
		
		ObjectArray oa = new ObjectArray();
		oa.processScore(ssArr);
	}
}
