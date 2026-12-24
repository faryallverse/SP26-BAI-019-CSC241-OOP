import java.io.Serializable;

public abstract class Item implements Serializable{

	private int id;
	private String name;
	private double purchaseCost;

	public Item(int id, String name, double cost){
		this.id = id;
		this.name = name;
		this.purchaseCost = cost;
	}

	public int getId(){
		return id;
	}

	public String getName(){
		return name;
	}

	public double getPurchaseCost(){
		return purchaseCost;
	}

	public abstract String getDescription();

}
