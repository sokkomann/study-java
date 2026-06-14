package arrayTest;

public class ArrTest01 {
	public static void main(String[] args) {
		int[][] arrData = {{3,4,5},{7,8,9}};		// 배열 값들을 다 가져오려면 6번 반복 - 행먼저 가져오고 열먼저 가져오고
		
		
		int rowLength = arrData.length;
		int colLength = arrData[0].length;
		int length = rowLength * colLength;
		
		
		for (int i = 0; i < arrData.length; i++) {			// 배열 행 길이를 먼저 가져옴 -> 2
			for (int j = 0; j < arrData[i].length; j++) {	// 배열 열 길이를 그다음 가져옴 -> 3
				System.out.print(arrData[i][j]+" ");		
			}			// arrData[i][j] 는 [0][0] [0][1] [0][2] 두번째 for문의 첫반복 끝나고 i값 1로 증가
		}				// 그다음 [1][0] [1][1] [1][2] 두번째 for문의 둘째반복 끝나고 i값 2로 증가 -> i<arrData.length 니까
	}					// i<2 검사하고 종료.
}
						// 배열의 1행(index0)에 접근하면 {3,4,5}의 첫번째 주소값
						// 그다음 배열의 1열(index0)에 접근하고 값을 가져오면 3 이 나옴
						// 배열이 우선 2행3열이라는걸 알아야함
