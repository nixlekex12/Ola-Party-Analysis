package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class sg implements Set, RandomAccess {
    private final ArrayList a;
    private final HashSet b;

    public sg() {
        this.a = new ArrayList();
        this.b = new HashSet();
    }

    public Comparable a() {
        return (Comparable) this.a.get(size() - 1);
    }

    public Comparable a(int r2) {
        return (Comparable) this.a.get(r2);
    }

    public void a(int r3, Comparable r4) {
        Comparable r0 = (Comparable) this.a.get(r3);
        this.b.remove(r0);
        this.a.set(r3, r4);
        this.b.add(r4);
    }

    public boolean a(Comparable r3) {
        if (contains(r3) == false) goto L7;
        return false;
    L7:
        if (isEmpty() == false) goto L9;
    L12:
        this.a.add(r3);
    L14:
        return this.b.add(r3);
    L9:
        if (r3.compareTo(a()) > 0) goto L12;
        this.a.add(b(r3), r3);
        goto L14
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return a((Comparable) r1);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection r4) {
        Iterator r5 = r4.iterator();
    L3:
        boolean r1 = false;
    L5:
        if (r5.hasNext() == false) goto L10;
        if (a((Comparable) r5.next()) == true) goto L9;
        if (r1 == false) goto L3;
    L9:
        r1 = true;
        goto L5
    L10:
        return r1;
    }

    public int b(Comparable r3) {
        int r4 = Collections.binarySearch(this.a, r3);
        if (r4 < 0) goto L5;
        Comparable r0 = a(r4);
    L7:
        if (r4 < 0) goto L12;
        if (r0 != a(r4)) goto L12;
        r4 = r4 - 1;
    L12:
        return r4 + 1;
    L5:
        return ~r4;
    }

    public Comparable b(int r2) {
        Comparable r3 = (Comparable) this.a.remove(r2);
        this.b.remove(r3);
        return r3;
    }

    public int c(Comparable r3) {
        int r4 = Collections.binarySearch(this.a, r3);
        if (r4 < 0) goto L5;
        Comparable r0 = a(r4);
    L8:
        if (r4 >= size()) goto L12;
        if (r0 != a(r4)) goto L12;
        r4 = r4 + 1;
    L12:
        return r4;
    L5:
        return ~r4;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.a.clear();
        this.b.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object r2) {
        return this.b.contains(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection r2) {
        return this.b.containsAll(r2);
    }

    public int d(Comparable r2) {
        if (r2 != null) goto L4;
        return -1;
    L4:
        if (contains(r2) == true) goto L7;
        return -1;
    L7:
        return b(r2);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.a.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object r3) {
        int r0 = d((Comparable) r3);
        if (r0 != (-1)) goto L6;
        return false;
    L6:
        this.a.remove(r0);
        return this.b.remove(r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection r4) {
        Iterator r5 = r4.iterator();
    L3:
        boolean r1 = false;
    L5:
        if (r5.hasNext() == false) goto L11;
        Object r2 = r5.next();
        if (r1 == true) goto L10;
        if (remove(r2) == false) goto L3;
    L10:
        r1 = true;
        goto L5
    L11:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection r6) {
        int r0 = size() - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L8;
        Comparable r3 = (Comparable) this.a.get(r0);
        if (r6.contains(r3) == true) goto L7;
        this.a.remove(r0);
        this.b.remove(r3);
        r2 = true;
    L7:
        r0 = r0 - 1;
        goto L3
    L8:
        return r2;
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.a.toArray();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] r2) {
        return this.a.toArray(r2);
    }
}
