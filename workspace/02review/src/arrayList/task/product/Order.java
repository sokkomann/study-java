package arrayList.task.product;

import java.util.ArrayList;
import java.util.Objects;

public class Order {
	private long id;
	private ArrayList<Product> products;
	private boolean productState;
	public static final ArrayList<Integer> totalPrices = new ArrayList<Integer>();
	
	{
		productState = true;
	}
	
	public Order() {
		products = new ArrayList<Product>();
	}

	public Order(long id, ArrayList<Product> products) {
		super();
		this.id = id;
		this.products = products;
	}

	public long getOrderNumber() {
		return id;
	}

	public void setOrderNumber(long id) {
		this.id = id;
	}

	public ArrayList<Product> getProducts() {
		return products;
	}

	public void setProducts(ArrayList<Product> products) {
		this.products = products;
	}

	public boolean isProductState() {
		return productState;
	}

	public void setProductState(boolean productState) {
		this.productState = productState;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", products=" + products + ", productState=" + productState + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		return id == other.id;
	}
}
