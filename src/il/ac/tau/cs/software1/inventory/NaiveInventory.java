package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectiblesArray;
	private int collectiblesCount;


	public NaiveInventory() {
		collectiblesArray = new Collectible[INITIAL_CAPACITY];
		collectiblesCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (collectiblesCount == collectiblesArray.length){
			Collectible[] newArray = new Collectible[collectiblesArray.length * 2];
			for (int i = 0; i < collectiblesArray.length; i++){
				newArray[i] = collectiblesArray[i];
			}
			collectiblesArray = newArray;
		}
		collectiblesArray[collectiblesCount] = collectible;
		collectiblesCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < collectiblesCount; i++){
			Collectible item = collectiblesArray[i];
			totalWeight += item.getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return collectiblesCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectiblesArray;
	}
}
