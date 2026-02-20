package day0901.exam0901;

public class StudentDTO {
	private String name;
	private int javaScore;
	private int oracleScore;
	
	public StudentDTO() {}
	public StudentDTO(String name, int javaScore, int oracleScore) {
		this.name = name;
		this.javaScore = javaScore;
		this.oracleScore = oracleScore;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public void setJavaScore(int javaScore) {
		this.javaScore = javaScore;
	}
	public int GetJavaScore() {
		return javaScore;
	}
	
	public void setOracleScore(int oracleScore) {
		this.oracleScore = oracleScore;
	}
	public int getOracleScore() {
		return oracleScore;
	}
}
