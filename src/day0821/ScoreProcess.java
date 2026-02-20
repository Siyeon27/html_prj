package day0821;

public class ScoreProcess {
	private String school;
	private String[] nameArr;
	private String[] subjectArr;
	private int[][] scoreArr;
	
	/**
	 * 성적처리할 학교명, 학생명, 과목명, 학생 점수를 입력
	 * @param school 학교명
	 * @param nameArr 학생명
	 * @param subjectArr 과목명
	 * @param scoreArr 학생 점수
	 */
	public ScoreProcess(String school, String[] nameArr, String[] subjectArr, int[][] scoreArr) {
		this.school = school;
		this.nameArr = nameArr;
		this.subjectArr = subjectArr;
		this.scoreArr = scoreArr;
	}
	
	public void scoreProcess() {
		int javaTotal = 0;
		int oracleTotal = 0;
		int jdbcTotal = 0;
		int scoreTotalAll = 0;
		
		int javaBestScore = 0;
		int bestStudentScore = 0;
		int bestStudentNum = 0;
		String bestStudentName = null;
		int[] oracleArr = new int[4];
		
		int scoreTotal = 0;
		double subjectCnt = scoreArr[0].length;
		
		System.out.printf("\t\t%s 성적처리\n", school);
		
		System.out.println("=====================================================");
		for(String subject: subjectArr) {
			System.out.printf("%s\t", subject);
		}
		
		System.out.println("\n=====================================================");
		for(int i = 0; i < scoreArr.length; i++) {
			
			System.out.printf("%d\t%s\t", i+1, nameArr[i]);
			
			for(int j = 0; j < scoreArr[i].length; j++) {
				
				if(j == 0) {
					javaTotal += scoreArr[i][j];
					
					if(javaBestScore < scoreArr[i][j]) {
						javaBestScore = scoreArr[i][j];
					}
					
				} else if(j == 1) {
					oracleTotal += scoreArr[i][j];
					
					for(int k = 0; k < oracleArr.length; k++) {
						if(oracleArr[k] < scoreArr[i][j]) {
							for(int l = 0; l < 3; l++) {
								System.out.println("\"" + oracleArr[l] + "\"");
								oracleArr[l] = oracleArr[l + 1];
							}
							
							oracleArr[0] = scoreArr[i][j];
						}
					}
					
				} else if(j == 2) {
					jdbcTotal += scoreArr[i][j];
				}
				
				scoreTotal += scoreArr[i][j];
				scoreTotalAll += scoreArr[i][j];
				
				System.out.printf("%d\t", scoreArr[i][j]);
			}
			System.out.printf("%d\t%.2f", scoreTotal, scoreTotal / subjectCnt);
			
			if(bestStudentScore < scoreTotal) {
				bestStudentName = nameArr[i];
				bestStudentNum = i;
			}
			
			scoreTotal = 0;
			System.out.println();
		}
		System.out.println("=====================================================");
		//각 과목의 총점을 구하고, 전체 총점과 전체 평균
		System.out.printf("\t자바   총점:\t%d\n", javaTotal);
		System.out.printf("\t오라클 총점:\t%d\n", oracleTotal);
		System.out.printf("\tjdbc 총점:\t%d\n", jdbcTotal);
		System.out.printf("\t전체   총점:\t%d\n", scoreTotalAll);
		System.out.printf("\t전체   평균:\t%.2f\n", scoreTotalAll / 12.0);
		System.out.printf("\t자바 과목의 최고점 [%d]\n", javaBestScore);
		System.out.printf("\t1등 학생의 번호 [%d] 이름 [%s]\n", bestStudentNum, bestStudentName);
		System.out.printf("\t오라클 점수의 오름차순 정렬 출력: %s, %s, %s, %s\n"
				, oracleArr[0], oracleArr[1], oracleArr[2], oracleArr[3]); // 72 80 85 99
	}
}
