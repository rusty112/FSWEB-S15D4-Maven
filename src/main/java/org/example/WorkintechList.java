package org.example;

import java.util.ArrayList;
import java.util.Collection;

public class WorkintechList<T extends Comparable<? super T>> extends ArrayList<T> {

    @Override
    public boolean add(T item) {
        if (contains(item)) {
            return false;
        }
        return super.add(item);
    }

    @Override
    public boolean addAll(Collection<? extends T> items) {
        boolean changed = false;
        for (T item : items) {
            changed |= add(item);
        }
        return changed;
    }

    public void sort() {
        super.sort(null);
    }

    @Override
    public boolean remove(Object item) {
        boolean removed = super.remove(item);
        sort();
        return removed;
    }
}
