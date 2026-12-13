package gad.radix;

public class BinaryBucket {

	private int[] bucket;
	// fromLeft ist die erste freie Stelle von links
	//fromRight ist die erste freie Stelle von rechts
	private int fromLeft = 0;
	private int fromRight;

	public BinaryBucket(int size) {
		bucket = new int[size];
		fromRight = size - 1;
	}


	public void insertLeft(int number) {
		if(fromLeft > fromRight || fromLeft == bucket.length || fromRight < 0){
			throw new ArrayIndexOutOfBoundsException("du hast den gültigen Bereich überschritten");
		}
		bucket[fromLeft++] = number;
	}

	public void insertRight(int number) {
		if(fromLeft > fromRight || fromLeft == bucket.length || fromRight < 0){
			throw new ArrayIndexOutOfBoundsException("du hast den gültigen Bereich überschritten");
		}
		bucket[fromRight--] = number;
	}

	public int getMid() {
		return fromLeft;
	}

	public int[] toArray() {
		int[] result = new int[bucket.length];
		int idx = 0;
		for (int i = 0; i < fromLeft; i++) {
			result[idx++] = bucket[i];
		}
		for (int i = bucket.length - 1;  i > fromRight; i--) {
			result[idx++] = bucket[i];
		}
		return result;
	}


	public int[] getBucket(){
		return bucket;
	}

	public void logArray(Result result) {
		result.logArray(bucket);
	}
}
