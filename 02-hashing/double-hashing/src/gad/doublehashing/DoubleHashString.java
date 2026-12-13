package gad.doublehashing;

public class DoubleHashString implements DoubleHashable<String> {
	int primeSize;

	public DoubleHashString(int primeSize) {
		this.primeSize = primeSize;
	}

	@Override
	public int hash(String key) {
		if( key == null || key.isEmpty()){
			return 0;
		}
		long hash = 0;
		long prime = 31;
		for(int i = 0; i < key.length(); i++){
			hash = ((hash * prime) + key.charAt(i)) % primeSize;
		}

		return (int) (hash + primeSize) % primeSize;

	}

	@Override
	public int hashTick(String key) {
		if( key == null || key.isEmpty()){
			return 1;
		}

		// Horner Schema
		//Reverse Processing
		long hash = 0;
		long prime = 37;
		for(int i = key.length() - 1; i >= 0; i--){
			hash = ((hash * prime) + key.charAt(i)) % (primeSize -1);
		}

		return (int) ((hash + primeSize -1 ) % (primeSize -1)) + 1;

	}

}
