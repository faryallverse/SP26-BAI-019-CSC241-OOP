import java.io.*;
import java.util.ArrayList;

public class InventoryManager{

	ArrayList<Item> items = new ArrayList<>();

	public void addItem(Item item){
		items.add(item);
	}

	public void removeItem(Item item){
		items.remove(item);
	}

	public ArrayList<Item> getItems(){
		return items;
	}

//Automated id for every sneaker entry
	public int nextId(){
		int maxId = 0;
	//for-each loop(For every item of type Item in the ArrayList items)
		for(Item item : items){
			if(item.getId() > maxId)
				maxId = item.getId();
		}
		return maxId + 1;
	}

//Saving an object to the file
	public void saveToFile(String path) throws IOException{
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))){
			oos.writeObject(items);
		}
	}

//FileOutputStream fos = new FileOutputStream(path);
//ObjectOutputStream oos = new ObjectOutputStream(fos);

//Loading saved data every time we run the app
	public void loadFromFile(String path) throws IOException, ClassNotFoundException{
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))){
			items = (ArrayList<Item>) ois.readObject();
		}
	}

}