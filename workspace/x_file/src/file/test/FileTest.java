package file.test;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileTest {
	public static void main(String[] args) throws IOException {	// 외부 파일을 읽을땐 빨간줄이 뜨는데 매번 트라이캐치 하기엔 귀찮으니까 이렇게 써준다.main메소드에 쓰지 않는다.

//		두개의 차이 - 절대 경로는 어디로 가라 딱 정해주고 상대 경로는 앞으로 뒤로 위로 가라 등등 현재 내 위치를 기준으로 달라진다		
		
//		절대경로	D:\gb_0900_hds\java\memo
//		상대경로	./, ../ 등
		
//		BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("./test.txt"));	// 목적지가 생김
//		BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("./dd.txt", true));	// 이어서 씀, 위는 덮어씀
//		bufferedWriter.write("잡채\n");
//		bufferedWriter.write("볶음밥\n");
//		bufferedWriter.write("짬뽕\n");
//		
//		bufferedWriter.close();		// 꼭 닫아주자
		
//		BufferedReader bufferedReader = null; 
		
//		try {
//			BufferedReader bufferedReader = new BufferedReader(new FileReader("./dsaf53fc.txt"))	// 파일이 없으니까 오류
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		}
		
//		try {
//			bufferedReader = new BufferedReader(new FileReader("./test.txt"));	// 파일이 없으니까 오류
//			String line = null;
//			
//			while((line = bufferedReader.readLine()) != null) {
//				System.out.println(line);
//			}
//			
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		}
//		bufferedReader.close();
	}
}
