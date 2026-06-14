package arrayList.task;

public class Question {
	public static void main(String[] args) {
		// ================================
		// ArrayList CRUD 실전 문제 모음
		// ================================

		// ============================================
		// 🌱 초급 문제 (기본 CRUD)
		// ============================================

		// 문제 1: 도서 관리 시스템
		// Book 클래스: title(String), author(String), year(int)
		// BookStore 클래스에 다음 메서드 구현:

		class Book {
		    private String title;
		    private Long id;
		    private int year;
		    // getter, setter, 생성자, toString 구현
		}

		class BookStore {
		    // 📝 1-1. 책 추가
		    // 힌트: DBConnecter.books.add() 사용
		    // public void addBook(Book book) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 1-2. 제목으로 책 찾기
		    // 힌트: for문으로 순회하며 title 비교
		    // 반환: 찾으면 Book 객체, 못 찾으면 null
		    // public Book findByTitle(String title) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 1-3. 저자로 책 전체 조회
		    // 힌트: 같은 저자의 모든 책을 List에 담아서 반환
		    // public List<Book> findByAuthor(String author) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 1-4. 제목으로 책 삭제
		    // 힌트: for문 + remove(i), 삭제 후 break
		    // public void deleteByTitle(String title) {
		    //     // 코드 작성
		    // }
		}

		// ============================================
		// 🔥 중급 문제 (조건, 정렬, 통계)
		// ============================================

		// 문제 2: 학생 성적 관리
		// Student 클래스: name(String), score(int), grade(String)
		// StudentManager 클래스에 다음 메서드 구현:

		class Student {
			private Long id;
		    private String name;
		    private int score;
		    private String grade;  // A, B, C, D, F
		    // getter, setter, 생성자 구현
		}

		class StudentManager {
		    // 📝 2-1. 점수로 등급 자동 계산하여 추가
		    // 힌트: 90이상 A, 80이상 B, 70이상 C, 60이상 D, 나머지 F
		    // public void addStudent(String name, int score) {
		    //     String grade = ?;  // 점수로 등급 계산
		    //     Student student = new Student(name, score, grade);
		    //     DBConnecter.students.add(student);
		    // }
		    
		    // 📝 2-2. 평균 점수 계산
		    // 힌트: 전체 합계 / 학생 수
		    // public double getAverageScore() {
		    //     // 코드 작성
		    // }
		    
		    // 📝 2-3. 특정 등급의 학생만 조회
		    // 힌트: if(student.getGrade().equals(grade))
		    // public List<Student> findByGrade(String grade) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 2-4. 점수 순으로 정렬 (내림차순)
		    // 힌트: Collections.sort() 또는 버블 정렬
		    // public List<Student> getSortedByScore() {
		    //     // 코드 작성 (어려우면 나중에!)
		    // }
		    
		    // 📝 2-5. 평균 이상 학생 수 계산
		    // 힌트: getAverageScore() 사용 후 카운트
		    // public int countAboveAverage() {
		    //     // 코드 작성
		    // }
		}

		// ============================================
		// 🚀 고급 문제 (복잡한 로직, 검증)
		// ============================================

		// 문제 3: 상품 재고 관리
		// Product 클래스: id(Long), name(String), price(int), stock(int)
		// InventoryManager 클래스에 다음 메서드 구현:

		class Product {
		    private Long id;
		    private String name;
		    private int price;
		    private int stock;  // 재고 수량
		    // getter, setter, 생성자 구현
		}

		class InventoryManager {
		    // 📝 3-1. 상품 추가 (중복 체크)
		    // 힌트: 같은 이름의 상품이 있으면 추가 안 함
		    // 반환: 성공 true, 실패 false
		    // public boolean addProduct(Product product) {
		    //     // 1. 같은 이름 상품 있는지 체크
		    //     // 2. 있으면 false 반환
		    //     // 3. 없으면 추가 후 true 반환
		    // }
		    
		    // 📝 3-2. 재고 추가 (입고)
		    // 힌트: id로 찾아서 stock 증가
		    // public void addStock(Long id, int quantity) {
		    //     // id로 상품 찾기
		    //     // stock += quantity
		    // }
		    
		    // 📝 3-3. 재고 감소 (판매)
		    // 힌트: 재고가 충분한지 확인 후 감소
		    // 반환: 성공 true, 재고 부족 false
		    // public boolean sellProduct(Long id, int quantity) {
		    //     // 1. 상품 찾기
		    //     // 2. stock >= quantity 체크
		    //     // 3. 충분하면 stock -= quantity, true 반환
		    //     // 4. 부족하면 false 반환
		    // }
		    
		    // 📝 3-4. 재고 부족 상품 조회 (10개 미만)
		    // 힌트: stock < 10인 상품들만 리스트로 반환
		    // public List<Product> getLowStockProducts() {
		    //     // 코드 작성
		    // }
		    
		    // 📝 3-5. 총 재고 가치 계산
		    // 힌트: 모든 상품의 (price * stock) 합계
		    // public long getTotalStockValue() {
		    //     // 코드 작성
		    // }
		}

		// ============================================
		// 💡 도전 문제 (실무 수준)
		// ============================================

		// 문제 4: 주문 관리 시스템
		// Order 클래스: orderId(Long), productName(String), quantity(int), 
//		               customerName(String), orderDate(String), status(String)
		// OrderManager 클래스에 다음 메서드 구현:

		class Order {
		    private Long Id;
		    private String productName;
		    private int quantity;
		    private String customerName;
		    private String orderDate;  // "2024-12-27" 형식
		    private String status;  // "대기", "배송중", "완료", "취소"
		    // getter, setter, 생성자 구현
		}

		class OrderManager {
		    // 📝 4-1. 주문 추가 (orderId 자동 증가)
		    // 힌트: 현재 가장 큰 orderId + 1
		    // public void createOrder(String productName, int quantity, 
		    //                        String customerName, String orderDate) {
		    //     // 1. 가장 큰 orderId 찾기
		    //     // 2. orderId = 최대값 + 1
		    //     // 3. status = "대기"로 설정
		    //     // 4. Order 객체 생성 후 추가
		    // }
		    
		    // 📝 4-2. 주문 상태 변경
		    // 힌트: orderId로 찾아서 status 변경
		    // public void updateStatus(Long orderId, String newStatus) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 4-3. 고객별 주문 목록 조회
		    // 힌트: customerName으로 필터링
		    // public List<Order> findByCustomer(String customerName) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 4-4. 특정 상태의 주문만 조회
		    // 힌트: status로 필터링
		    // public List<Order> findByStatus(String status) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 4-5. 특정 기간 주문 조회
		    // 힌트: startDate <= orderDate <= endDate
		    // String 비교: compareTo() 사용
		    // public List<Order> findByDateRange(String startDate, String endDate) {
		    //     // 날짜 문자열 비교
		    //     // "2024-12-01".compareTo("2024-12-27") < 0
		    // }
		    
		    // 📝 4-6. 주문 취소 (배송중/완료는 취소 불가)
		    // 힌트: status 확인 후 취소 가능 여부 판단
		    // 반환: 성공 true, 실패 false
		    // public boolean cancelOrder(Long orderId) {
		    //     // 1. 주문 찾기
		    //     // 2. status가 "대기"인지 확인
		    //     // 3. "대기"면 status = "취소", true 반환
		    //     // 4. 아니면 false 반환
		    // }
		    
		    // 📝 4-7. 상품별 주문 통계
		    // 힌트: 같은 상품명끼리 수량 합계
		    // 반환: Map<String, Integer> (상품명, 총 수량)
		    // 어려우면 나중에 시도!
		    // public Map<String, Integer> getProductStatistics() {
		    //     // 코드 작성
		    // }
		}

		// ============================================
		// 🎯 종합 문제 (여러 기능 결합)
		// ============================================

		// 문제 5: 회원 등급 관리 시스템
		// Member 클래스: memberId(Long), name(String), point(int), 
//		                grade(String), joinDate(String)
		// MemberService 클래스에 다음 메서드 구현:

		class Member {
		    private Long Id;
		    private String name;
		    private int point;
		    private String grade;  // "브론즈", "실버", "골드", "VIP"
		    private String joinDate;
		    // getter, setter, 생성자 구현
		}

		class MemberService {
		    // 등급 기준: 1000미만 브론즈, 3000미만 실버, 5000미만 골드, 5000이상 VIP
		    
		    // 📝 5-1. 회원 가입 (자동 등급 부여)
		    // 힌트: memberId 자동 증가, point = 0, grade = "브론즈"
		    // public void register(String name, String joinDate) {
		    //     // 코드 작성
		    // }
		    
		    // 📝 5-2. 포인트 적립 (등급 자동 갱신)
		    // 힌트: point 증가 후 등급 재계산
		    // public void earnPoints(Long memberId, int points) {
		    //     // 1. 회원 찾기
		    //     // 2. point += points
		    //     // 3. 새 등급 계산 후 설정
		    // }
		    
		    // 📝 5-3. 포인트 사용
		    // 힌트: 포인트 부족하면 사용 불가
		    // 반환: 성공 true, 부족 false
		    // public boolean usePoints(Long memberId, int points) {
		    //     // 1. 회원 찾기
		    //     // 2. point >= points 체크
		    //     // 3. 충분하면 point -= points, 등급 재계산, true
		    //     // 4. 부족하면 false
		    // }
		    
		    // 📝 5-4. 등급별 회원 수 조회
		    // 힌트: 각 등급마다 몇 명인지 세기
		    // public void printGradeStatistics() {
		    //     int bronze = 0, silver = 0, gold = 0, vip = 0;
		    //     // 코드 작성
		    //     System.out.println("브론즈: " + bronze + "명");
		    //     // ...
		    // }
		    
		    // 📝 5-5. VIP 회원 전용 혜택 대상자 조회
		    // 힌트: grade가 "VIP"인 회원만
		    // public List<Member> getVIPMembers() {
		    //     // 코드 작성
		    // }
		    
		    // 📝 5-6. 휴면 회원 조회 (1년 이상 미접속)
		    // 힌트: joinDate가 1년 이전인 회원 (문자열 비교)
		    // 어려우면 스킵!
		    // public List<Member> getDormantMembers(String currentDate) {
		    //     // 코드 작성
		    // }
		}

		// ============================================
		// ✅ 체크리스트
		// ============================================
		/*
		초급 (문제 1):
		□ 기본 CRUD 구현 (추가, 조회, 삭제)
		□ 특정 조건으로 검색

		중급 (문제 2):
		□ 통계 계산 (평균, 개수)
		□ 조건부 조회 (등급별, 점수별)
		□ 정렬 (선택 사항)

		고급 (문제 3):
		□ 중복 체크
		□ 재고 관리 (증감)
		□ 복잡한 계산 (총 가치)

		도전 (문제 4):
		□ 자동 ID 생성
		□ 상태 관리
		□ 기간별 조회
		□ 비즈니스 로직 (취소 조건)

		종합 (문제 5):
		□ 등급 시스템
		□ 포인트 관리
		□ 통계 출력
		□ 날짜 비교

		💡 팁:
		1. 한 문제씩 차근차근!
		2. 테스트 코드 작성해서 확인
		3. 막히면 이전에 만든 코드 참고
		4. equals() 오버라이드 잊지 말기!
		*/
	}
}
