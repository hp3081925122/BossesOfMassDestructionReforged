package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.data;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class HistoricalData<T> implements List<T> {
    private final int maxHistory;
    private final List<T> history;

    public HistoricalData(T initialValue, int maxHistory) {
        if (maxHistory < 2) {
            throw new IllegalArgumentException("Max History cannot be less than 2");
        }
        this.maxHistory = maxHistory;
        this.history = new ArrayList<>();
        this.history.add(initialValue);
    }

    @Override
    public int size() {
        return history.size();
    }

    @Override
    public boolean isEmpty() {
        return history.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return history.contains(o);
    }

    @Override
    public @NotNull Iterator<T> iterator() {
        return history.iterator();
    }

    @Override
    public Object @NotNull [] toArray() {
        return history.toArray();
    }

    @Override
    public <T1> T1 @NotNull [] toArray(T1 @NotNull [] a) {
        return history.toArray(a);
    }

    @Override
    public boolean add(T value) {
        history.add(value);
        if (history.size() > maxHistory) {
            history.remove(0);
        }
        return true;
    }

    @Override
    public void add(int index, T value) {
        throw new UnsupportedOperationException("Add with index is not supported.");
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends T> c) {
        for (T value : c) {
            add(value);
        }
        return true;
    }

    @Override
    public boolean addAll(int index, @NotNull Collection<? extends T> c) {
        throw new UnsupportedOperationException("AddAll with index is not supported.");
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> c) {
        return new HashSet<>(history).containsAll(c);
    }

    @Override
    public boolean remove(Object o) {
        return history.remove(o);
    }

    @Override
    public T remove(int index) {
        return history.remove(index);
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> c) {
        return history.removeAll(c);
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> c) {
        return history.retainAll(c);
    }

    @Override
    public void clear() {
        history.clear();
    }

    @Override
    public T get(int past) {
        if (past < 0) {
            throw new IllegalArgumentException("Past cannot be negative");
        }
        int clampedPast = Math.max(history.size() - 1 - past, 0);
        return history.get(clampedPast);
    }

    public List<T> getAll() {
        return new ArrayList<>(history);
    }

    @Override
    public T set(int index, T element) {
        return history.set(index, element);
    }

    @Override
    public int indexOf(Object o) {
        return history.indexOf(o);
    }

    @Override
    public int lastIndexOf(Object o) {
        return history.lastIndexOf(o);
    }

    @Override
    public @NotNull ListIterator<T> listIterator() {
        return history.listIterator();
    }

    @Override
    public @NotNull ListIterator<T> listIterator(int index) {
        return history.listIterator(index);
    }

    @Override
    public @NotNull List<T> subList(int fromIndex, int toIndex) {
        return history.subList(fromIndex, toIndex);
    }
}
