public class Sneaker extends Item implements Sellable{

	private String brandName;
	private String size;
	private String condition;
	private double profit;
	private boolean authenticated;
	private boolean sold;
	private double salePrice;

	Sneaker(int id, String brand, String name, String size, String condition, double cost){
		super(id, name, cost);
		this.brandName = brand;
		this.size = size;
		this.condition = condition;
	}

	public String getBrandName(){
		return brandName;
	}

	public String getSize(){
		return size;
	}

	public String getCondition(){
		return condition;
	}

	public double getSalePrice(){
		return salePrice;
	}


//To sell a sneaker
	public void sell(double price){
		this.salePrice = price;
		sold = true;
	}

//To check if a sneaker is sold
	public boolean isSold(){
		return sold;
	}

//To calculate the profit from the sale
	public double calculateProfit(){
		return salePrice - getPurchaseCost();
	}

//To get a basic description of the sneaker (Brand name | Sneaker name | Sneaker size | Sneaker condition)
	public String getDescription(){
		return brandName + " | " + getName() + " | " + size + " | " + condition;
	}

}