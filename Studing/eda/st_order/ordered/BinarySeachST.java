package br.ufc.crateus.eda.st.ordered;

import java.util.ArrayList;
import java.util.List;

public class BinarySeachST<K extends Comparable<K>, V> implements OrderedST<K, V> {

    private ArrayList<K> keys;
    private ArrayList<V> values;

    public BinarySeachST() {
        keys = new ArrayList<>();
        values = new ArrayList<>();
    }

    // Custo: O(log N)
    @Override
    public int rank(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        int lo = 0, hi = keys.size() - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = key.compareTo(keys.get(mid));
            if (cmp < 0) hi = mid - 1;
            else if (cmp > 0) lo = mid + 1;
            else return mid;
        }
        return lo;
    }

    // Custo: O(log N) para a busca binária
    @Override
    public V get(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        if (isEmpty()) return null;
        int i = rank(key);
        if (i < keys.size() && keys.get(i).compareTo(key) == 0) {
            return values.get(i);
        }
        return null;
    }

    // Custo: O(log N) para busca + O(N) para inserção no ArrayList (devido ao deslocamento/shift)
    @Override
    public void put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        if (value == null) {
            delete(key);
            return;
        }
        
        int i = rank(key);
        // Atualizar se já existir
        if (i < keys.size() && keys.get(i).compareTo(key) == 0) {
            values.set(i, value);
            return;
        }
        
        // Inserir deslocando elementos (O(N))
        keys.add(i, key);
        values.add(i, value);
    }

    // Custo: O(log N) para busca + O(N) para o deslocamento no ArrayList
    @Override
    public void delete(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        if (isEmpty()) return;
        
        int i = rank(key);
        if (i < keys.size() && keys.get(i).compareTo(key) == 0) {
            keys.remove(i);
            values.remove(i);
        }
    }

    // Custo: O(log N)
    @Override
    public boolean contains(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        return get(key) != null;
    }

    // Custo: O(1)
    @Override
    public int size() {
        return keys.size();
    }

    // Custo: O(1)
    @Override
    public boolean isEmpty() {
        return keys.isEmpty();
    }

    // Custo: O(N) onde N é o tamanho atual, para iterar e criar a lista
    @Override
    public Iterable<K> keys() {
        if (isEmpty()) return new ArrayList<>();
        return keys(min(), max());
    }

    // Custo: O(1)
    @Override
    public K min() {
        if (isEmpty()) return null;
        return keys.get(0); // Menor valor está na primeira posição
    }

    // Custo: O(1)
    @Override
    public K max() {
        if (isEmpty()) return null;
        return keys.get(keys.size() - 1); // Maior valor está na última posição
    }

    // Custo: O(N) deslocando tudo uma casa para a esquerda
    @Override
    public void deleteMin() {
        if (isEmpty()) return;
        delete(min());
    }

    // Custo: O(1) (remoção do último elemento final na lista array é O(1) amortizado)
    @Override
    public void deleteMax() {
        if (isEmpty()) return;
        delete(max());
    }

    // Custo: O(log N)
    @Override
    public K floor(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        int i = rank(key);
        if (i < keys.size() && keys.get(i).compareTo(key) == 0) return keys.get(i);
        if (i == 0) return null;
        return keys.get(i - 1);
    }

    // Custo: O(log N)
    @Override
    public K ceiling(K key) {
        if (key == null) throw new IllegalArgumentException("A chave nao pode ser nula");
        int i = rank(key);
        if (i == keys.size()) return null;
        return keys.get(i);
    }

    // Custo: O(1)
    @Override
    public K select(int i) {
        if (i < 0 || i >= size()) throw new IllegalArgumentException("Indice fora dos limites");
        return keys.get(i);
    }

    // Custo: O(log N) devido ao cálculo dos dois ranks
    @Override
    public int size(K lo, K hi) {
        if (lo == null || hi == null) throw new IllegalArgumentException("As chaves nao podem ser nulas");
        if (lo.compareTo(hi) > 0) return 0;
        if (contains(hi)) return rank(hi) - rank(lo) + 1;
        else return rank(hi) - rank(lo);
    }

    // Custo: O(log N + M) onde M é o número de chaves no intervalo a ser retornado
    @Override
    public Iterable<K> keys(K lo, K hi) {
        if (lo == null || hi == null) throw new IllegalArgumentException("As chaves nao podem ser nulas");
        List<K> list = new ArrayList<>();
        if (lo.compareTo(hi) > 0) return list;
        for (int i = rank(lo); i < rank(hi); i++) {
            list.add(keys.get(i));
        }
        if (contains(hi)) {
            list.add(keys.get(rank(hi)));
        }
        return list;
    }
}
