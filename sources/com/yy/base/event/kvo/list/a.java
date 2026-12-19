package com.yy.base.event.kvo.list;

import androidx.annotation.NonNull;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> implements List<T> {
    private List<T> a;
    private final e b;
    private final String c;

    public a(e r2, String r3) {
        this(r2, r3, null);
    }

    public a(e r1, String r2, List<T> r3) {
        this.b = r1;
        this.c = r2;
        if (r3 != null) goto L5;
        r3 = new ArrayList();
    L5:
        this.a = r3;
    }

    private boolean a(Collection<?> r11, boolean r12) {
        Iterator<T> r0 = this.a.iterator();
        int r2 = 0;
        KvoListHelper.a r5 = null;
        boolean r3 = false;
        int r4 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        if (r11.contains(r0.next()) != r12) goto L12;
        r0.remove();
        if (r5 != null) goto L10;
        r5 = new KvoListHelper.a(r4, 1);
    L11:
        r3 = true;
    L14:
        r4 = r4 + 1;
        goto L4
    L10:
        r5.b++;
        goto L11
    L12:
        if (r5 == null) goto L14;
        KvoListHelper.f(this.b, this.c, this, r5.a - r2, r5.b);
        r2 = r2 + r5.b;
        r5 = null;
        goto L14
    L15:
        if (r5 == null) goto L17;
        KvoListHelper.f(this.b, this.c, this, r5.a - r2, r5.b);
    L17:
        return r3;
    }

    @Override // java.util.List
    public void add(int r3, T r4) {
        this.a.add(r3, r4);
        KvoListHelper.c(this.b, this.c, this, r3, 1);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T r5) {
        int r0 = size();
        boolean r6 = this.a.add(r5);
        if (r6 == false) goto L5;
        KvoListHelper.c(this.b, this.c, this, r0, 1);
    L5:
        return r6;
    }

    @Override // java.util.List
    public boolean addAll(int r4, Collection<? extends T> r5) {
        boolean r0 = this.a.addAll(r4, r5);
        if (r0 == false) goto L5;
        KvoListHelper.c(this.b, this.c, this, r4, r5.size());
    L5:
        return r0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> r5) {
        int r0 = size();
        boolean r1 = this.a.addAll(r5);
        if (r1 == false) goto L5;
        KvoListHelper.c(this.b, this.c, this, r0, r5.size());
    L5:
        return r1;
    }

    public void b(int r3, int r4) {
        if (r3 == r4) goto L5;
        T r0 = this.a.remove(r3);
        this.a.add(r4, r0);
        KvoListHelper.e(this.b, this.c, this, r3, r4);
        return;
    }

    public void c(int r4, int r5) {
        if (r4 < 0) goto L9;
        if (r5 > size()) goto L9;
        if (r4 > r5) goto L9;
        this.a.subList(r4, r5).clear();
        KvoListHelper.f(this.b, this.c, this, r4, r5 - r4);
        return;
    L9:
        throw new IndexOutOfBoundsException("invalid index fromIndex: " + r4 + " toIndex: " + r5);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        int r0 = size();
        this.a.clear();
        KvoListHelper.f(this.b, this.c, this, 0, r0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object r2) {
        return this.a.contains(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> r2) {
        return this.a.containsAll(r2);
    }

    public void d(@NonNull Collection<? extends T> r2) {
        this.a.clear();
        this.a.addAll(r2);
        KvoListHelper.h(this.b, this.c, this);
    }

    public List<T> e() {
        return this.a;
    }

    @Override // java.util.List
    public T get(int r2) {
        return this.a.get(r2);
    }

    @Override // java.util.List
    public int indexOf(Object r2) {
        return this.a.indexOf(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this.b, this.c, this);
    }

    @Override // java.util.List
    public int lastIndexOf(Object r2) {
        return this.a.lastIndexOf(r2);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return new b(this.b, this.c, this);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int r4) {
        return new b(this.b, this.c, this, r4);
    }

    @Override // java.util.List
    public T remove(int r5) {
        T r0 = this.a.remove(r5);
        KvoListHelper.f(this.b, this.c, this, r5, 1);
        return r0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object r4) {
        int r5 = this.a.indexOf(r4);
        if (r5 < 0) goto L5;
        this.a.remove(r5);
        KvoListHelper.f(this.b, this.c, this, r5, 1);
    L5:
        if (r5 >= 0) goto L9;
        return false;
    L9:
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> r2) {
        return a(r2, true);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> r2) {
        return a(r2, false);
    }

    @Override // java.util.List
    public T set(int r4, T r5) {
        T r6 = this.a.set(r4, r5);
        KvoListHelper.g(this.b, this.c, this, r4, 1);
        return r6;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.a.size();
    }

    @Override // java.util.List
    public List<T> subList(int r2, int r3) {
        return this.a.subList(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.a.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(E[] r2) {
        return (E[]) this.a.toArray(r2);
    }
}
