package org.jsoup.helper;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ChangeNotifyingArrayList<E> extends ArrayList<E> {
    public ChangeNotifyingArrayList(int r1) {
        super(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int r1, E r2) {
        onContentsChanged();
        super.add(r1, r2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r1) {
        onContentsChanged();
        return super.add(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int r1, Collection<? extends E> r2) {
        onContentsChanged();
        return super.addAll(r1, r2);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> r1) {
        onContentsChanged();
        return super.addAll(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        onContentsChanged();
        super.clear();
    }

    public abstract void onContentsChanged();

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E remove(int r1) {
        onContentsChanged();
        return (E) super.remove(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r1) {
        onContentsChanged();
        return super.remove(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> r1) {
        onContentsChanged();
        return super.removeAll(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int r1, int r2) {
        onContentsChanged();
        super.removeRange(r1, r2);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> r1) {
        onContentsChanged();
        return super.retainAll(r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int r1, E r2) {
        onContentsChanged();
        return (E) super.set(r1, r2);
    }
}
