package methodTest;

public class MethodTask08 {
//	5개의 정수를 입력받고 최대값과 최소값을 구해주는 메소드
	
	void getMaxAndMin(int[] arData, int[] arResult) {	// 배열 arResult 에 최대값 최소값을 담아서 가져오기 위해 이렇게 작성.
		arResult[0] = arData[0];			// 일단 arResult[0]하고 [1]에
	    arResult[1] = arData[0];			// max, min 대신 arResult[0] arResult[1] 에 담은거임
	      
	    for (int i = 1; i < arData.length; i++) {
	    	if(arResult[0] < arData[i]) {
	    		arResult[0] = arData[i];
	        }
	        if(arResult[1] > arData[i]) {
	        	arResult[1] = arData[i];
	        }
	    }
	}
//	int[] getMaxAndMin(int[] arData){
//		int[] arResult = new int [2];
//		
//		arResult[0] = arData[0];
//		arResult[1] = arData[0];
//		for (int i = 1; i < arData.length; i++) {
//			if(arResult[0] < arData[i]) {
//				arResult[0] = arData[i];
//			}
//			if(arResult[1] > arData[i]) {
//	        	arResult[1] = arData[i];
//	        }
//		}
//		return arResult;
//	}
	public static void main(String[] args) {
		MethodTask08 m = new MethodTask08();
		int[] arData = {3, 5, 2, 1, 7};
		int[] arResult = new int[2];
		m.getMaxAndMin(arData, arResult);
      
		System.out.println(arResult[0]);
		System.out.println(arResult[1]);
	}
}
