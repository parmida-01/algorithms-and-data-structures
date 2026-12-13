package gad.doublehashing;

public class DoubleHashInt implements DoubleHashable<Integer> {
	int primeSize;

	public DoubleHashInt(int primeSize) {
		this.primeSize = primeSize;
	}

	@Override
	public int hash(Integer key) {
		// negative zahlen
		long k = key & Long.MAX_VALUE;
		long prime = 2654435761L;

		//Multiplikationsmethode
		long hash = (k*prime) % primeSize;

		return (int) hash;
	}

	@Override
	public int hashTick(Integer key) {
		long k = key & Long.MAX_VALUE;
		long prime = 1610612741L;
		long hash = ((k * prime + 1) % (primeSize -1 )) + 1;

		return (int) hash;
	}
}
