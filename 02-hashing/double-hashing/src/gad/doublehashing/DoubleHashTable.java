package gad.doublehashing;

import java.util.Optional;

public class DoubleHashTable<K, V> {
	int primeSize;
	Pair<K,V>[] pairs;
	DoubleHashable<K> dH;
	int collisions = 0;
	int rehashes = 0;

	@SuppressWarnings("unchecked")
	public DoubleHashTable(int primeSize, HashableFactory<K> hashableFactory) {
		// Erstellt ein Array von Pairs: (Pair<K, V>[]) new Pair[primeSize];
		this.pairs = new Pair[primeSize];
		this.dH = hashableFactory.create(primeSize);
		this.primeSize = primeSize;

	}

	public int hash(K key, int i) {
		int result = (dH.hash(key) + i* dH.hashTick(key)) % primeSize;
		return result < 0 ? result + primeSize : result;
	}

	public boolean insert(K k, V v) {

		for(int i = 0; i < primeSize; i++){
			int hash = hash(k,i);
			Pair<K, V> pair = pairs[hash];
			if(pair != null && pair.one().equals(k)){
				pairs[hash] = new Pair<K,V>(k,v);
				return true;
			} else if(pair == null){
				pairs[hash] = new Pair<>(k,v);
				if(i != 0){
					collisions++;
				}
				rehashes += i;
				return true;
			}
		}

		return false;
	}

	public Optional<V> find(K k) {
		for(int i = 0; i < primeSize; i++){
			Pair<K, V> pair = pairs[hash(k, i)];
			if(pair == null){
				return Optional.empty();
			}else if(pair.one().equals(k)){
				return Optional.of(pair.two());
			}
		}
		return Optional.empty();
	}

	public int collisions() {
		return collisions;
	}

	public int maxRehashes() {
		return rehashes;
	}
}
