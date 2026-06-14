package anonymousTest02;

public class Road {
   public static void main(String[] args) {
//	   [실습]
//			   나이키 회사를 설립한다.
//
//			   잠실점은 일반 판매를 진행하는 지점이고,
//			   강남점은 무료 나눔 행사를 진행하는 지점이다.
//
//			   지점을 새로 오픈하면, 본사에 정해진 양식에 맞춰 최초 1회 등록해야한다.
//
//			   무료 나눔 행사중이라면, "무료 나눔 행사" 출력
//			   일반 판매중이라면, 판매를 직접 해본다(sell() 사용).
//
//			   무료 나눔 행사중인 지점은 판매 방식을 등록할 필요 없다.
      
	   Nike jamsil = new Nike();
	   Nike gangnam = new Nike();	// 지점에서 틀을 구현해
      
      
	   gangnam.register(new Form() {	// 익명 내부클래스임. 이름없음 메소드 안이어도 결국엔 클래스 안에서 생성
		   
         @Override
         public void sell(String order) {	// 이제 강남 지점에서 구현
            for (int i = 0; i < getMenu().length; i++) {
               if(getMenu()[i].equals(order)) {
                  System.out.println(order + "판매 완료");
               }
            }
            
         }
         
         @Override
         public String[] getMenu() {
            return new String[] {"축구공", "농구공", "운동화", "축구화"};
         }
      });
      
      	jamsil.register(new NikeAdapter() {
		
		@Override
		public void sell(String order) {	
			for (int i = 0; i < args.length; i++) {
				if(getMenu()[i].equals(order)){
					System.out.println("나눔 행사로 "+order+" 나눔 완료");
				}
			}
		}
		
		@Override
		public String[] getMenu() {
			return new String[] {		// jamsil 객체로 getMenu() 로 배열에 저장
				"싸인볼","유니폼","모자","옷"
			};
		}
      });
   }
}