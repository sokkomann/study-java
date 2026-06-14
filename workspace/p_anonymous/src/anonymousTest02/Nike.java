package anonymousTest02;

public class Nike {		// 본사에서 틀 구현 안해.
   public void register(Form form) {
      for (int i = 0; i < form.getMenu().length; i++) {
         System.out.println(form.getMenu()[i]);
      }
      if(form instanceof NikeAdapter) {
    	  System.out.println("무료 나눔 매장입니다.");
      }else {
    	  form.sell("축구공");
      }
      
      
   }
}
