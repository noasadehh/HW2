package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

    private Collectible[] items;
	private int counter;

	public NaiveInventory() {
	counter = 0;
	items = new Collectible[INITIAL_CAPACITY]; 
	}

	@Override
	public void collect(Collectible collectible) {
	if (items.length == counter) {
		Collectible[] items2 = new Collectible[2*items.length];
		for (int i=0 ; i<items.length; i++){
			items2[i] = items[i];
		} 
        items = items2;
	}
	items[counter] = collectible;
	counter++;

	}


	@Override
	public float getTotalWeight() {
	float result = 0;
		for (int i=0 ; i<counter ; i++)
			result += items[i].getWeight();
		return result;
	}

	@Override
	public int getCurrentCount() {
		return counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
