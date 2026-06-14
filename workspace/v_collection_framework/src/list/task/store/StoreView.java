package list.task.store;

public class StoreView {
	public static void main(String[] args) {
		Store store = new Store();
		Electronic products1 = new Electronic("개좋은 냉장고", 3_990_000, "LG", "가전제품");
		Electronic products2 = new Electronic("갤럭시S23", 1_190_000, "SAMSUNG", "휴대폰");
		Electronic products3 = new Electronic("그램", 990_000, "LG", "노트북");
		Electronic products4 = new Electronic("아이폰17", 2_550_000, "APPLE", "휴대폰");
		
		store.add(products1);
		store.add(products2);
		store.add(products3);
		store.add(products4);
		
		store.findByName("그램");
		System.out.println(store.findByBrand("LG"));
		System.out.println(store.findLowAverage());
		
		products3.setCategory("가전제품");
		store.changeCategory(products3);
		System.out.println(products3);
	}
}
