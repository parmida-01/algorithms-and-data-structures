package gad.simplehash;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class Hashtable<K, V> {
    private List<Pair<K, V>>[] table;
    private final int[] a;
    private final int aLength;
    private final int tableLength;

    @SuppressWarnings("unchecked")
    public Hashtable(int minSize, int[] a) {
        // TODO: Change and complete
        tableLength = getNextPowerOfTwo(minSize);
        table = (List<Pair<K, V>>[]) new List[tableLength];
        for (int i = 0; i < tableLength; i++) {
            table[i] = new ArrayList<>();
        }
        this.a = a;
        this.aLength = a.length;
    }

    public List<Pair<K, V>>[] getTable() {
        return table;
    }

    public static int getNextPowerOfTwo(int i) {
        int value = 1;
        while (value < i) {
            value *= 2;
        }
        return value;
    }

    public static int fastModulo(int i, int divisor) {
        return i & (divisor - 1);
    }

    private byte[] bytes(K k) {
        return k.toString().getBytes(StandardCharsets.UTF_8);
    }

    public int h(K k, ModuloHelper mH) {
        byte[] x = bytes(k);
        int sum = 0;
        int length = x.length;
        for (int i = 0; i < length; i++) {
            sum += x[i] * a[i % aLength];
        }
        return fastModulo(sum, tableLength);
    }

    public void insert(K k, V v, ModuloHelper mH) {
        table[h(k, mH)].add(new Pair<>(k, v));
    }

    public boolean remove(K k, ModuloHelper mH) {
        int index = h(k, mH);
        return table[index].removeIf(kvPair -> kvPair.one().equals(k));
    }

    public Optional<V> find(K k, ModuloHelper mH) {
        int index = h(k, mH);

        return table[index].stream()
                .filter(kvPair -> kvPair.one().equals(k))
                .map(Pair::two)
                .findFirst();
    }

    public List<V> findAll(K k, ModuloHelper mH) {
        int index = h(k, mH);
        return table[index].stream()
                .filter(kvPair -> kvPair.one().equals(k))
                .map((kvPair) -> kvPair.two())
                .toList();
    }

    public Stream<Pair<K, V>> stream() {
        return Stream.of(table).filter(Objects::nonNull).flatMap(List::stream);
    }

    public Stream<K> keys() {
        return stream().map(Pair::one).distinct();
    }

    public Stream<V> values() {
        return stream().map(Pair::two);
    }
}
