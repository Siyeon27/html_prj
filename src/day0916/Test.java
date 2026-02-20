package day0916;

/**
 * 인터페이스가 추상method를 하나만 가지도록 만들려면 @FunctionalInterface annotation을 정의
 */
@FunctionalInterface
public interface Test {
	public void temp(int i);
//	public void temp2(int i); //추상 method는 여러개 정의 가능 => Lambda 식에서 사용 불가
//	public void temp3(int i);
}
