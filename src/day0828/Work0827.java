package day0828;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Work0827 {
   public String dateFormat(int num) {
      Locale[] loc = {Locale.KOREA, Locale.GERMAN, Locale.US, Locale.JAPAN};
      
      //num이 0, 1, 2, 3, 4가 아니면 num을 0으로 변경
      if(num < -1 || num > 5) {
    	  num = 0;
      }
      
      DateTimeFormatter dtf=DateTimeFormatter.ofPattern("MM-dd-yyyy a EEEE HH:mm:ss",loc[num]);
      LocalDateTime ldt=LocalDateTime.now();
      return ldt.format(dtf);
   }//dateFormat
   public String backUpFile(String file) {
      StringBuilder sb = new StringBuilder(file);

      //입력받은 파일명에서 가장 마지막에 나오는 .의 인덱스 얻기(파일명 .이 여러개 구성될 수 있다)
      int lastDotIndex = sb.lastIndexOf(".");

      if(lastDotIndex != -1) {//확장자가 있는 파일
         sb.insert(lastDotIndex, "_bak");
      } else {//확장자가 없는 파일: hosts
         sb.append("_bak");
      }

      return sb.toString();
   }//backUpFile

}
//class