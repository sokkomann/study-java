package classTest;

class Car {		
   String brand;	//필드
   int price;		//필드
   String color;	//필드
   
   public Car() {;}	// 그냥 기본적으로 기본생성자 직접 만들어놓자. 
   					// 내가 직접 생성자를 만들었기 때문에 만들어야지
   public Car(String brand, int price, String color){
      this.brand = brand;
      this.price = price;
      this.color = color;
   }
   
   public Car(String brand, int price) {
      this.brand = brand;
      this.price = price;
   }
   
   public Car(String brand) {
      this.brand = brand;
   }
   
   void printInfo() {	// 지역변수가 전역변수랑 같은 이름이면 this를 붙여야하는데 이런경우 컴파일러가 알아서 붙여줌. 생략되어있다고 본다
	   					// 쉽게생각해서 누가봐도 전역변수 쓴거임.
      System.out.println(brand + ", " + price + ", " + color);
   }
}

public class ClassTest02 {
   public static void main(String[] args) {
      Car mom = new Car("Benz", 10000, "Black");
      mom.brand = "ds";
      Car daddy = new Car("BMW");
      Car myCar = new Car("Morning", 2000);
      
      mom.printInfo();
      daddy.printInfo();
      myCar.printInfo();
   }
}

